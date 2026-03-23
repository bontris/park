import { TestBed } from '@angular/core/testing';

import { ServiciosportipovehiculoService } from './serviciosportipovehiculo.service';

describe('ServiciosportipovehiculoService', () => {
  let service: ServiciosportipovehiculoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ServiciosportipovehiculoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
