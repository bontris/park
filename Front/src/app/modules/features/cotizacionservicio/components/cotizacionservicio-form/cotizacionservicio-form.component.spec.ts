import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CotizacionservicioFormComponent } from './cotizacionservicio-form.component';

describe('CotizacionservicioFormComponent', () => {
  let component: CotizacionservicioFormComponent;
  let fixture: ComponentFixture<CotizacionservicioFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CotizacionservicioFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CotizacionservicioFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
