import { TestBed } from '@angular/core/testing';

import { ReportePrincipalService } from './reporte-principal.service';

describe('ReportePrincipalService', () => {
  let service: ReportePrincipalService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ReportePrincipalService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
