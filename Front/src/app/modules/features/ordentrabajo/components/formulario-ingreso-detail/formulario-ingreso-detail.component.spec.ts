import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormularioIngresoDetailComponent } from './formulario-ingreso-detail.component';

describe('FormularioIngresoDetailComponent', () => {
  let component: FormularioIngresoDetailComponent;
  let fixture: ComponentFixture<FormularioIngresoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FormularioIngresoDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FormularioIngresoDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
