import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ServiciosportipovehiculoFormComponent } from './serviciosportipovehiculo-form.component';

describe('ServiciosportipovehiculoFormComponent', () => {
  let component: ServiciosportipovehiculoFormComponent;
  let fixture: ComponentFixture<ServiciosportipovehiculoFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ServiciosportipovehiculoFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ServiciosportipovehiculoFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
