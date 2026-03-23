import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CotizacionservicioListComponent } from './cotizacionservicio-list.component';

describe('CotizacionservicioListComponent', () => {
  let component: CotizacionservicioListComponent;
  let fixture: ComponentFixture<CotizacionservicioListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CotizacionservicioListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CotizacionservicioListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
