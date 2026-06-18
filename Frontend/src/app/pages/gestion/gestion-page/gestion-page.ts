import { Component } from '@angular/core';

export class GestionPageComponent {
  tab = 'candidatos';
}

@Component({
  selector: 'app-gestion-page',
  standalone: false,
  templateUrl: './gestion-page.html',
  styleUrl: './gestion-page.scss',
})
export class GestionPage extends GestionPageComponent {}
