import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ServiciosportipovehiculoListComponent } from './serviciosportipovehiculo-list.component';

describe('ServiciosportipovehiculoListComponent', () => {
  let component: ServiciosportipovehiculoListComponent;
  let fixture: ComponentFixture<ServiciosportipovehiculoListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ServiciosportipovehiculoListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ServiciosportipovehiculoListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
