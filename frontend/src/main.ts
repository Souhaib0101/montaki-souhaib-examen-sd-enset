import { Component } from '@angular/core';
import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { Beneficiaries } from './app/beneficiaries';
import { Transfers } from './app/transfers';
import { Assistant } from './app/assistant';

@Component({
  selector: 'bank-app',
  imports: [RouterLink, RouterLinkActive, RouterOutlet],
  template: `
    <header>
      <strong>Espace bancaire</strong>
      <nav aria-label="Navigation principale">
        <a routerLink="/beneficiaires" routerLinkActive="active" ariaCurrentWhenActive="page">Bénéficiaires</a>
        <a routerLink="/virements" routerLinkActive="active" ariaCurrentWhenActive="page">Virements</a>
        <a routerLink="/assistant" routerLinkActive="active" ariaCurrentWhenActive="page">Assistant</a>
      </nav>
    </header>
    <main><router-outlet /></main>
  `
})
class App {}

bootstrapApplication(App, {
  providers: [provideHttpClient(), provideRouter([
    { path: 'beneficiaires', component: Beneficiaries },
    { path: 'virements', component: Transfers },
    { path: 'assistant', component: Assistant },
    { path: '**', redirectTo: 'beneficiaires' }
  ])]
}).catch(console.error);
