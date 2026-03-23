import { Component, OnDestroy, OnInit, ViewEncapsulation } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Subject, takeUntil } from 'rxjs';
import { FuseMediaWatcherService } from '@fuse/services/media-watcher';
import { FuseNavigationService, FuseVerticalNavigationComponent } from '@fuse/components/navigation';
import { Navigation } from 'app/core/navigation/navigation.types';
import { NavigationService } from 'app/core/navigation/navigation.service';
import { User } from 'app/core/user/user.types';
import { UserService } from 'app/core/user/user.service';
import { environment } from 'environments/environment';
import { NotificacionService } from 'app/modules/features/notificacion/services/notificacion.service';
import { Base } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';

@Component({
    selector     : 'classy-layout',
    templateUrl  : './classy.component.html',
    encapsulation: ViewEncapsulation.None
})
export class ClassyLayoutComponent extends Base implements OnInit, OnDestroy
{
    isScreenSmall: boolean;
    navigation: Navigation;
    user: User;
    version: string;

    totalNotifications: string = '0';

    private _unsubscribeAll: Subject<any> = new Subject<any>();

    /**
     * Constructor
     */
    constructor(
        private _activatedRoute: ActivatedRoute,
        private _router: Router,
        private _navigationService: NavigationService,
        private _userService: UserService,
        private _fuseMediaWatcherService: FuseMediaWatcherService,
        private _fuseNavigationService: FuseNavigationService,
        private notificacionService: NotificacionService,
    )
    {
        super();
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Accessors
    // -----------------------------------------------------------------------------------------------------

    /**
     * Getter for current year
     */
    get currentYear(): number
    {
        return new Date().getFullYear();
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Lifecycle hooks
    // -----------------------------------------------------------------------------------------------------

    /**
     * On init
     */
    ngOnInit(): void
    {
        // Subscribe to navigation data
        this._navigationService.navigation$
            .pipe(takeUntil(this._unsubscribeAll))
            .subscribe((navigation: Navigation) => {
                this.navigation = navigation;
            });

        // Subscribe to the user service
        this._userService.user$
            .pipe((takeUntil(this._unsubscribeAll)))
            .subscribe((user: User) => {
                this.user = JSON.parse(user.toString());
            });

        // Subscribe to media changes
        this._fuseMediaWatcherService.onMediaChange$
            .pipe(takeUntil(this._unsubscribeAll))
            .subscribe(({matchingAliases}) => {

                // Check if the screen is small
                this.isScreenSmall = !matchingAliases.includes('md');
            });
        
        this.countNotificacion();   
        this.version = environment.version;
    }

    /**
     * On destroy
     */
    ngOnDestroy(): void
    {
        // Unsubscribe from all subscriptions
        this._unsubscribeAll.next(null);
        this._unsubscribeAll.complete();
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    /**
     * Toggle navigation
     *
     * @param name
     */
    toggleNavigation(name: string): void
    {
        // Get the navigation
        const navigation = this._fuseNavigationService.getComponent<FuseVerticalNavigationComponent>(name);

        if ( navigation )
        {
            // Toggle the opened status
            navigation.toggle();
        }
    }

    /**
     * Sign out
    */
    signOut(): void
    {
        this._router.navigate(['/sign-out']);
    }

    /**
     * Perfil
     */
     perfilUser(): void
     {
         let UsuarioRolId = JSON.parse(localStorage.getItem('authenticatedData'));
         this._router.navigate(['/usuario/usuario/perfilusuario/'+UsuarioRolId.userId]);
     }

     getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

     getFilterByRole() {
        let filtersInt = new Array<FilterController>();
        let stringOptions = this.getStringSelector();
        let booleanOptions = this.getBooleanSelector();

        filtersInt.push(
            new FilterController('Usuario', stringOptions, null, FilterTypeOptions.INPUT, 'usuarioId', false,
                [this.getUserId()], SmnetDefaultSelector.EQUALS)
        );

        /**Leido */
        filtersInt.push(
            new FilterController('Leido', booleanOptions, null, FilterTypeOptions.INPUT, 'leido', false, ['true'], SmnetDefaultSelector.EQUALS)
        );
        return filtersInt;

    }

     countNotificacion() {
         console.log('countNotificacion*******');
        let listPageParameter = this.searchData(
            this.getFilterByRole(),
            null,
            this._userService.getHeader(),
            null
        );
        this.notificacionService.countNotificacion(listPageParameter).subscribe({
            next: (data: string) => {
                this.totalNotifications = data;
            },
            error: (err) => {
                console.log(err);   
            },
        });
     }
}
