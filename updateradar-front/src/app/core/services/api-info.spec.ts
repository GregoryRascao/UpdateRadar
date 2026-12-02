import { TestBed } from '@angular/core/testing';
import { ApiUnfo } from './api-unfo';

describe('ApiUnfo', () => {
  let service: ApiUnfo;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ApiUnfo);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
