import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VotosResumen } from './votos-resumen';

describe('VotosResumen', () => {
  let component: VotosResumen;
  let fixture: ComponentFixture<VotosResumen>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [VotosResumen],
    }).compileComponents();

    fixture = TestBed.createComponent(VotosResumen);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
