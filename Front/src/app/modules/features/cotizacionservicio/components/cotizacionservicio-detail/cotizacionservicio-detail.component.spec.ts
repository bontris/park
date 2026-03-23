import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CotizacionservicioDetailComponent } from './cotizacionservicio-detail.component';

describe('CotizacionservicioDetailComponent', () => {
  let component: CotizacionservicioDetailComponent;
  let fixture: ComponentFixture<CotizacionservicioDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CotizacionservicioDetailComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CotizacionservicioDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
