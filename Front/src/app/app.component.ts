import { Component } from '@angular/core';
import { BehaviorSubject, concat, of, Subject, Subscription } from 'rxjs';
import { interval } from 'rxjs/internal/observable/interval';
import { delay, startWith, switchMap, takeUntil, tap } from 'rxjs/operators';
import { WebPushNotificationsService } from './shared/service/web-push-notifications.service';
import { environment } from 'environments/environment';

@Component({
    selector   : 'app-root',
    templateUrl: './app.component.html',
    styleUrls  : ['./app.component.scss']
})
export class AppComponent
{

    timeInterval: Subscription;
    suscription: Subscription;
    title = 'Polling in angular';
    status:any;

    triggerRefresh = new BehaviorSubject(true);
    private ngUnsubscribe: Subject<any> = new Subject();

    /**
     * Constructor
     */
    constructor(private webPushNotificationsService: WebPushNotificationsService)
    {
    }

    ngOnInit() {
        this.webPushNotificationsService.requestPermission();

        this.timeInterval = interval( environment.timerPoll )
    .pipe(
      delay( environment.timerPoll ),
      switchMap(() => this.webPushNotificationsService.consultarNotificaciones())
    ).subscribe(res => console.log(res),
      err => console.log('HTTP Error', err));


    }

    getDate() {
        return of(new Date());
    }

}
