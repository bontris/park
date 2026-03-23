import { Route } from '@angular/router';
import { AuthGuard } from 'app/core/auth/guards/auth.guard';
import { NoAuthGuard } from 'app/core/auth/guards/noAuth.guard';
import { LayoutComponent } from 'app/layout/layout.component';
import { InitialDataResolver } from 'app/app.resolvers';

// @formatter:off
/* eslint-disable max-len */
/* eslint-disable @typescript-eslint/explicit-function-return-type */
export const appRoutes: Route[] = [

    // Redirect empty path to '/example'
    {path: '', pathMatch : 'full', redirectTo: 'dashboard'},

    // Redirect signed in user to the '/example'
    //
    // After the user signs in, the sign in page will redirect the user to the 'signed-in-redirect'
    // path. Below is another redirection for that path to redirect the user to the desired
    // location. This is a small convenience to keep all main routes together here on this file.
    {path: 'signed-in-administrador', pathMatch : 'full', redirectTo: 'dashboard/supervision'},
    {path: 'signed-in-supervisor', pathMatch : 'full', redirectTo: 'dashboard/supervision'},
    {path: 'signed-in-entidad', redirectTo: 'dashboard/entidad'},
    {path: 'signed-in-taller', pathMatch : 'full', redirectTo: 'dashboard/taller'},
    {path: 'signed-in-redirect', pathMatch : 'full', redirectTo: 'dashboard'},

    // Auth routes for guests
    {
        path: '',
        canActivate: [NoAuthGuard],
        canActivateChild: [NoAuthGuard],
        component: LayoutComponent,
        data: {
            layout: 'empty'
        },
        children: [
            {path: 'confirmation-required', loadChildren: () => import('app/modules/auth/confirmation-required/confirmation-required.module').then(m => m.AuthConfirmationRequiredModule)},
            {path: 'forgot-password', loadChildren: () => import('app/modules/auth/forgot-password/forgot-password.module').then(m => m.AuthForgotPasswordModule)},
            {path: 'change-password', loadChildren: () => import('app/modules/auth/change-password/change-password.module').then(m => m.AuthChangePasswordModule)},
            // {path: 'reset-password', loadChildren: () => import('app/modules/auth/reset-password/reset-password.module').then(m => m.AuthResetPasswordModule)},
            {path: 'sign-in', loadChildren: () => import('app/modules/auth/sign-in/sign-in.module').then(m => m.AuthSignInModule)},
            {path: 'sign-up', loadChildren: () => import('app/modules/auth/sign-up/sign-up.module').then(m => m.AuthSignUpModule)}
        ]
    },

    // Auth routes for authenticated users
    {
        path: '',
        canActivate: [AuthGuard],
        canActivateChild: [AuthGuard],
        component: LayoutComponent,
        data: {
            layout: 'empty'
        },
        children: [
            {path: 'sign-out', loadChildren: () => import('app/modules/auth/sign-out/sign-out.module').then(m => m.AuthSignOutModule)},
            {path: 'unlock-session', loadChildren: () => import('app/modules/auth/unlock-session/unlock-session.module').then(m => m.AuthUnlockSessionModule)}
        ]
    },

    // Landing routes
    {
        path: '',
        component  : LayoutComponent,
        data: {
            layout: 'empty'
        },
        children   : [
            {path: 'home', loadChildren: () => import('app/modules/landing/home/home.module').then(m => m.LandingHomeModule)},
        ]
    },

    // Admin routes
    {
        path       : '',
        canActivate: [AuthGuard],
        canActivateChild: [AuthGuard],
        component  : LayoutComponent,
        resolve    : {
            initialData: InitialDataResolver,
        },
        children   : [
            {path: 'example', loadChildren: () => import('app/modules/admin/example/example.module').then(m => m.ExampleModule)},
            {path: 'usuario', loadChildren: () => import('app/modules/features/usuario/usuario.module').then(m => m.UsuarioModule)},
            {path: 'rol', loadChildren: () => import('app/modules/features/rol/rol.module').then(m => m.RolModule)},
            {path: 'permiso', loadChildren: () => import('app/modules/features/permiso/permiso.module').then(m => m.PermisoModule)},
            {path: 'auditoriausuarios', loadChildren: () => import('app/modules/features/auditoriausuarios/auditoriausuarios.module').then(m => m.AuditoriaUsuariosModule)},
            {path: 'dominio', loadChildren: () => import('app/modules/features/dominio/dominio.module').then(m => m.DominioModule)},
            {path: 'organizacion', loadChildren: () => import('app/modules/features/organizacion/organizacion.module').then(m => m.OrganizacionModule)},
            {path: 'categoriataller', loadChildren: () => import('app/modules/features/categoriataller/categoriataller.module').then(m => m.CategoriatallerModule)},


            {path: 'entidad', loadChildren: () => import('app/modules/features/entidad/entidad.module').then(m => m.EntidadModule)},
            {path: 'vehiculo', loadChildren: () => import('app/modules/features/vehiculo/vehiculo.module').then(m => m.VehiculoModule)},
            {path: 'marca', loadChildren: () => import('app/modules/features/marca/marca.module').then(m => m.MarcaModule)},
            {path: 'serie', loadChildren: () => import('app/modules/features/serie/serie.module').then(m => m.SerieModule)},
            {path: 'tipovehiculo', loadChildren: () => import('app/modules/features/tipovehiculo/tipovehiculo.module').then(m => m.TipovehiculoModule)},
            {path: 'repuesto', loadChildren: () => import('app/modules/features/repuesto/repuesto.module').then(m => m.RepuestoModule)},
            {path: 'tiporepuesto', loadChildren: () => import('app/modules/features/tiporepuesto/tiporepuesto.module').then(m => m.TiporepuestoModule)},
            {path: 'repuestosportipovehiculo', loadChildren: () => import('app/modules/features/repuestosportipovehiculo/repuestosportipovehiculo.module').then(m => m.RepuestosportipovehiculoModule)},

            
            {path: 'dashboard', loadChildren: () => import('app/modules/features/reportes/reportes.module').then(m => m.ReportesModule)},
            {path: 'inspeccion', loadChildren: () => import('app/modules/features/inspeccion/inspeccion.module').then(m => m.InspeccionModule)},
            {path: 'sistema', loadChildren: () => import('app/modules/features/sistema/sistema.module').then(m => m.SistemaModule)},
            {path: 'subsistema', loadChildren: () => import('app/modules/features/subsistema/subsistema.module').then(m => m.SubsistemaModule)},
            {path: 'servicio', loadChildren: () => import('app/modules/features/servicio/servicio.module').then(m => m.ServicioModule)},
            {path: 'serviciosportipovehiculo', loadChildren: () => import('app/modules/features/serviciosportipovehiculo/serviciosportipovehiculo.module').then(m => m.ServiciosportipovehiculoModule)},
            {path: 'parametro', loadChildren: () => import('app/modules/features/parametro/parametro.module').then(m => m.ParametroModule)},
            {path: 'ordentrabajo', loadChildren: () => import('app/modules/features/ordentrabajo/ordentrabajo.module').then(m => m.OrdenTrabajoModule)},
            {path: 'archivo', loadChildren: () => import('app/modules/features/archivo/archivo.module').then(m => m.ArchivoModule)},
            {path: 'parametrouser', loadChildren: () => import('app/modules/features/parametrouser/parametrouser.module').then(m => m.ParametrouserModule)},
            {path: 'entidadot', loadChildren: () => import('app/modules/features/entidadot/entidadot.module').then(m => m.EntidadotModule)},
            {path: 'tallerot', loadChildren: () => import('app/modules/features/tallerot/tallerot.module').then(m => m.TallerotModule)},
            {path: 'presupuesto', loadChildren: () => import('app/modules/features/presupuesto/presupuesto.module').then(m => m.PresupuestoModule)},
            {path: 'contratos', loadChildren: () => import('app/modules/features/contratos/contratos.module').then(m => m.ContratosModule)},
            {path: 'categoriatallerrep', loadChildren: () => import('app/modules/features/categoriatallerrep/categoriatallerrep.module').then(m => m.CategoriatallerrepModule)},
            {path: 'tipomantenimiento', loadChildren: () => import('app/modules/features/tipomantenimiento/tipomantenimiento.module').then(m => m.TipomantenimientoModule)},
            {path: 'diasfestivos', loadChildren: () => import('app/modules/features/diasfestivos/diasfestivos.module').then(m => m.DiasfestivosModule)},


            {path: 'tema', loadChildren: () => import('app/modules/features/tema/tema.module').then(m => m.TemaModule)},
            {path: 'notificacion', loadChildren: () => import('app/modules/features/notificacion/notificacion.module').then(m => m.NotificacionModule)},
            {path: 'mensaje', loadChildren: () => import('app/modules/features/mensaje/mensaje.module').then(m => m.MensajeModule)},
            {path: 'cotizacionrepuesto', loadChildren: () => import('app/modules/features/cotizacionrepuesto/cotizacionrepuesto.module').then(m => m.CotizacionrepuestoModule)},
            {path: 'cotizacionservicio', loadChildren: () => import('app/modules/features/cotizacionservicio/cotizacionservicio.module').then(m => m.CotizacionservicioModule)},
            
            { path: '**', redirectTo: '' } 
        ]
    }
];
