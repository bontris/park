import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormPresupuestoDialogComponent } from './form-presupuesto-dialog.component';

describe('FormPresupuestoDialogComponent', () => {
  let component: FormPresupuestoDialogComponent;
  let fixture: ComponentFixture<FormPresupuestoDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FormPresupuestoDialogComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FormPresupuestoDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
