import { TestBed } from '@angular/core/testing';

import { LazydatamodelService } from './lazydatamodel.service';

describe('LazydatamodelService', () => {
  let service: LazydatamodelService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(LazydatamodelService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
