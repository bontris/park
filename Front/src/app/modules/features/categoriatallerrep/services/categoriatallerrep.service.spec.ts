import { TestBed } from '@angular/core/testing';

import { CategoriatallerrepService } from './categoriatallerrep.service';

describe('CategoriatallerrepService', () => {
  let service: CategoriatallerrepService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CategoriatallerrepService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
