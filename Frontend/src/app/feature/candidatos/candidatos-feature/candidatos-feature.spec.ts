import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CandidatosFeature } from './candidatos-feature';

describe('CandidatosFeature', () => {
  let component: CandidatosFeature;
  let fixture: ComponentFixture<CandidatosFeature>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CandidatosFeature],
    }).compileComponents();

    fixture = TestBed.createComponent(CandidatosFeature);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
