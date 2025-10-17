import { CommonModule } from '@angular/common';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { DoneFn } from 'jasmine';
import { HelloService } from '../../core/services/hello.service';
import { HelloComponent } from './hello.component';

describe('HelloComponent', () => {
  let component: HelloComponent;
  let fixture: ComponentFixture<HelloComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CommonModule, HttpClientTestingModule],
      declarations: [HelloComponent],
      providers: [
        {
          provide: HelloService,
          useValue: {
            fetchHello: () => of({ message: 'Hello GE Vernova 🚀' })
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(HelloComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should expose helloResponse$ observable', (done: DoneFn) => {
    component.helloResponse$.subscribe((response) => {
      expect(response.message).toEqual('Hello GE Vernova 🚀');
      done();
    });
  });
});
