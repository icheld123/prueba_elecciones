import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VotosPagina } from './votos-pagina';

describe('VotosPagina', () => {
  let component: VotosPagina;
  let fixture: ComponentFixture<VotosPagina>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [VotosPagina],
    }).compileComponents();

    fixture = TestBed.createComponent(VotosPagina);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
