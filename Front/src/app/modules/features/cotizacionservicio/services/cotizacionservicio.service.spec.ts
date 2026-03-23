import { TestBed } from '@angular/core/testing';

import { CotizacionservicioService } from './cotizacionservicio.service';

describe('CotizacionservicioService', () => {
  let service: CotizacionservicioService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CotizacionservicioService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
