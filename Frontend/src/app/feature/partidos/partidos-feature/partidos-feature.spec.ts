import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PartidosFeature } from './partidos-feature';

describe('PartidosFeature', () => {
  let component: PartidosFeature;
  let fixture: ComponentFixture<PartidosFeature>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [PartidosFeature],
    }).compileComponents();

    fixture = TestBed.createComponent(PartidosFeature);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
