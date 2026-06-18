import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionPage } from './gestion-page';

describe('GestionPage', () => {
  let component: GestionPage;
  let fixture: ComponentFixture<GestionPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [GestionPage],
    }).compileComponents();

    fixture = TestBed.createComponent(GestionPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
