import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VotosPage } from './votos-page';

describe('VotosPage', () => {
  let component: VotosPage;
  let fixture: ComponentFixture<VotosPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [VotosPage],
    }).compileComponents();

    fixture = TestBed.createComponent(VotosPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
