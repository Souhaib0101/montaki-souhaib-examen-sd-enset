import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { BankApi, Beneficiary, errorMessage, NewTransfer, readProjection, Transfer, TransferStatus } from './bank-api';

function emptyTransfer(): Omit<NewTransfer, 'amount'> & { amount: number | null } {
  return { beneficiaryId: '', sourceRib: '', amount: null, description: '', type: 'NORMAL' };
}

@Component({
  imports: [FormsModule, DatePipe],
  templateUrl: './transfers.html'
})
export class Transfers {
  private readonly api = inject(BankApi);
  readonly beneficiaries = signal<Beneficiary[]>([]);
  readonly rows = signal<Transfer[]>([]);
  readonly busy = signal(false);
  readonly message = signal('');
  readonly error = signal('');
  draft = emptyTransfer();

  ngOnInit() { void this.refresh(); }

  beneficiaryName(id: string): string {
    const beneficiary = this.beneficiaries().find(b => b.id === id);
    return beneficiary ? `${beneficiary.firstName} ${beneficiary.lastName}` : id;
  }

  async refresh(expected?: (transfer: Transfer) => boolean) {
    this.busy.set(true);
    this.error.set('');
    try {
      await Promise.all([
        firstValueFrom(this.api.beneficiaries()).then(rows => this.beneficiaries.set(rows)),
        readProjection(this.api.transfers(), expected).then(rows => this.rows.set(rows))
      ]);
    } catch (err) { this.error.set(errorMessage(err)); }
    finally { this.busy.set(false); }
  }

  async create() {
    const amount = this.draft.amount;
    if (amount === null) return;
    this.busy.set(true);
    this.message.set('');
    this.error.set('');
    try {
      const id = await firstValueFrom(this.api.createTransfer({ ...this.draft, amount }));
      this.message.set(`Création acceptée : ${id}`);
      this.draft = emptyTransfer();
      await this.refresh(t => t.id === id);
    } catch (err) { this.error.set(errorMessage(err)); }
    finally { this.busy.set(false); }
  }

  async changeStatus(id: string, status: Exclude<TransferStatus, 'PENDING'>) {
    this.busy.set(true);
    this.message.set('');
    this.error.set('');
    try {
      await firstValueFrom(this.api.changeStatus(id, status));
      this.message.set(`Changement d’état accepté : ${status}.`);
      await this.refresh(t => t.id === id && t.status === status);
    } catch (err) { this.error.set(errorMessage(err)); }
    finally { this.busy.set(false); }
  }
}
