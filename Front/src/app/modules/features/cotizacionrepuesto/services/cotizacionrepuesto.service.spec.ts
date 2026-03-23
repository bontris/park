import { TestBed } from '@angular/core/testing';

import { CotizacionrepuestoService } from './cotizacionrepuesto.service';

describe('CotizacionrepuestoService', () => {
  let service: CotizacionrepuestoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CotizacionrepuestoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
