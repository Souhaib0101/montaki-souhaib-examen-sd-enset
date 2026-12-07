import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { firstValueFrom, Observable, timer } from 'rxjs';

export type PersonType = 'PHYSICAL' | 'LEGAL';
export type TransferStatus = 'PENDING' | 'EXECUTED' | 'REJECTED' | 'CANCELED';
export interface NewBeneficiary {
  firstName: string;
  lastName: string;
  rib: string;
  personType: PersonType;
}
export interface Beneficiary extends NewBeneficiary { id: string; }
export interface NewTransfer {
  beneficiaryId: string;
  sourceRib: string;
  amount: number;
  description: string;
  type: 'NORMAL' | 'INSTANT';
}
export interface Transfer extends NewTransfer { id: string; date: string; status: TransferStatus; }

@Injectable({ providedIn: 'root' })
export class BankApi {
  private readonly http = inject(HttpClient);

  beneficiaries() { return this.http.get<Beneficiary[]>('/api/query/beneficiaries/all'); }
  transfers() { return this.http.get<Transfer[]>('/api/query/transfers/all'); }

  createBeneficiary(body: NewBeneficiary) {
    return this.http.post('/api/commands/beneficiaries/create', body, { responseType: 'text' });
  }
  createTransfer(body: NewTransfer) {
    return this.http.post('/api/commands/transfers/create', body, { responseType: 'text' });
  }
  changeStatus(id: string, status: TransferStatus) {
    return this.http.put<void>(`/api/commands/transfers/${encodeURIComponent(id)}/status`, { status });
  }
  ask(message: string) {
    return this.http.post<{ answer: string }>('/api/chat', { message });
  }
}

// L'écriture Axon peut être confirmée avant la mise à jour de la projection JPA.
// Relire brièvement la projection sans jamais renvoyer la commande.
export async function readProjection<T>(source: Observable<T[]>, expected?: (row: T) => boolean) {
  let rows = await firstValueFrom(source);
  for (let attempt = 0; expected && !rows.some(expected) && attempt < 5; attempt++) {
    await firstValueFrom(timer(400));
    rows = await firstValueFrom(source);
  }
  return rows;
}

export function errorMessage(error: unknown): string {
  if (error instanceof HttpErrorResponse) {
    if (error.status === 0) return 'Impossible de joindre la passerelle.';
    if (error.status >= 500) return `Service indisponible ou en erreur (HTTP ${error.status}).`;
    if (typeof error.error === 'string' && !error.error.startsWith('<')) return error.error;
    return error.error?.detail || error.error?.message || `Requête refusée (HTTP ${error.status}).`;
  }
  return 'Une erreur est survenue.';
}
