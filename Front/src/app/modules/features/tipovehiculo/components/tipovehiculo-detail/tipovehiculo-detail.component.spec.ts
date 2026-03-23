import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TipovehiculoDetailComponent } from './tipovehiculo-detail.component';

describe('TipovehiculoDetailComponent', () => {
  let component: TipovehiculoDetailComponent;
  let fixture: ComponentFixture<TipovehiculoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TipovehiculoDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TipovehiculoDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
