import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ServiciosportipovehiculoDetailComponent } from './serviciosportipovehiculo-detail.component';

describe('ServiciosportipovehiculoDetailComponent', () => {
  let component: ServiciosportipovehiculoDetailComponent;
  let fixture: ComponentFixture<ServiciosportipovehiculoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ServiciosportipovehiculoDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ServiciosportipovehiculoDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
