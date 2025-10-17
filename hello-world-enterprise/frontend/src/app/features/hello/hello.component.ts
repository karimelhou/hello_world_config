import { ChangeDetectionStrategy, Component } from '@angular/core';
import { Observable } from 'rxjs';
import { HelloService } from '../../core/services/hello.service';
import { HelloResponse } from '../../shared/models/hello.model';

@Component({
  selector: 'app-hello',
  templateUrl: './hello.component.html',
  styleUrls: ['./hello.component.scss'],
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class HelloComponent {
  readonly helloResponse$: Observable<HelloResponse> = this.helloService.fetchHello();

  constructor(private readonly helloService: HelloService) {}
}
