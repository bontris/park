import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SistemaDetailComponent } from './sistema-detail.component';

describe('SistemaDetailComponent', () => {
  let component: SistemaDetailComponent;
  let fixture: ComponentFixture<SistemaDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SistemaDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(SistemaDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
