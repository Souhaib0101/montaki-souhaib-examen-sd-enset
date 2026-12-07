import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { BankApi, errorMessage } from './bank-api';

@Component({
  imports: [FormsModule],
  template: `
    <h1>Assistant bancaire</h1>
    <p>Consultez les bénéficiaires et les virements. L’assistant ne peut pas les modifier.</p>
    <section aria-live="polite">
      @for (entry of history(); track $index) {
        <article><strong>{{ entry.author }}</strong><p class="answer">{{ entry.text }}</p></article>
      }
    </section>
    <form (ngSubmit)="send()">
      <label>Votre question<textarea name="question" required rows="3" [(ngModel)]="question"
        placeholder="Quels virements sont encore en attente ?"></textarea></label>
      <button [disabled]="busy() || !question.trim()">{{ busy() ? 'Réponse en cours…' : 'Envoyer' }}</button>
      @if (error()) { <p role="alert">{{ error() }}</p> }
    </form>
  `
})
export class Assistant {
  private readonly api = inject(BankApi);
  readonly history = signal<{ author: string; text: string }[]>([]);
  readonly busy = signal(false);
  readonly error = signal('');
  question = '';

  async send() {
    const question = this.question.trim();
    if (!question || this.busy()) return;
    this.busy.set(true);
    this.error.set('');
    this.history.update(entries => [...entries, { author: 'Vous', text: question }]);
    this.question = '';
    try {
      const { answer } = await firstValueFrom(this.api.ask(question));
      this.history.update(entries => [...entries, { author: 'Assistant', text: answer }]);
    } catch (err) {
      this.error.set(errorMessage(err));
      if (!this.question) this.question = question;
    } finally { this.busy.set(false); }
  }
}
