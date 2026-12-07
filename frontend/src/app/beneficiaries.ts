import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { BankApi, Beneficiary, errorMessage, NewBeneficiary, readProjection } from './bank-api';

function emptyBeneficiary(): NewBeneficiary {
  return { firstName: '', lastName: '', rib: '', personType: 'PHYSICAL' };
}

@Component({
  imports: [FormsModule],
  templateUrl: './beneficiaries.html'
})
export class Beneficiaries {
  private readonly api = inject(BankApi);
  readonly rows = signal<Beneficiary[]>([]);
  readonly busy = signal(false);
  readonly message = signal('');
  readonly error = signal('');
  draft = emptyBeneficiary();

  ngOnInit() { void this.refresh(); }

  async refresh(createdId?: string) {
    this.busy.set(true);
    this.error.set('');
    try {
      this.rows.set(await readProjection(this.api.beneficiaries(), createdId ? b => b.id === createdId : undefined));
    } catch (err) { this.error.set(errorMessage(err)); }
    finally { this.busy.set(false); }
  }

  async create() {
    this.busy.set(true);
    this.message.set('');
    this.error.set('');
    try {
      const id = await firstValueFrom(this.api.createBeneficiary(this.draft));
      this.message.set(`Création acceptée : ${id}`);
      this.draft = emptyBeneficiary();
      await this.refresh(id);
    } catch (err) { this.error.set(errorMessage(err)); }
    finally { this.busy.set(false); }
  }
}
