import { TestBed } from '@angular/core/testing';

import { CategoriatallerService } from './categoriataller.service';

describe('CategoriatallerService', () => {
  let service: CategoriatallerService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CategoriatallerService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
