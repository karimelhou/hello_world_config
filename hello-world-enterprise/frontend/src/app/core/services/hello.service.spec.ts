import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { environment } from '../../../environments/environment';
import { HelloService } from './hello.service';

describe('HelloService', () => {
  let service: HelloService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });

    service = TestBed.inject(HelloService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should call hello endpoint', () => {
    service.fetchHello().subscribe((response) => {
      expect(response.message).toEqual('Hello GE Vernova 🚀');
    });

    const req = httpMock.expectOne(`${environment.apiUrl}/api/v1/hello`);
    expect(req.request.method).toBe('GET');
    req.flush({ message: 'Hello GE Vernova 🚀' });
  });
});
