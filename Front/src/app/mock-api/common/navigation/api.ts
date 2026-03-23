import { Injectable } from '@angular/core';
import { cloneDeep } from 'lodash-es';
import { FuseNavigationItem } from '@fuse/components/navigation';
import { FuseMockApiService } from '@fuse/lib/mock-api';
import {
    compactNavigation,
    defaultNavigation,
    futuristicNavigation,
    horizontalNavigation,
} from 'app/mock-api/common/navigation/data';

@Injectable({
    providedIn: 'root',
})
export class NavigationMockApi {
    private readonly _compactNavigation: FuseNavigationItem[] =
        compactNavigation;
    private readonly _defaultNavigation: FuseNavigationItem[] =
        defaultNavigation;
    private readonly _futuristicNavigation: FuseNavigationItem[] =
        futuristicNavigation;
    private readonly _horizontalNavigation: FuseNavigationItem[] =
        horizontalNavigation;

    /**
     * Constructor
     */
    constructor(private _fuseMockApiService: FuseMockApiService) {
        // Register Mock API handlers
        this.registerHandlers();
    }

    // -----------------------------------------------------------------------------------------------------
    // @ Public methods
    // -----------------------------------------------------------------------------------------------------

    /**
     * Register Mock API handlers
     */
    registerHandlers(): void {
        // -----------------------------------------------------------------------------------------------------
        // @ Navigation - GET
        // -----------------------------------------------------------------------------------------------------
        this._fuseMockApiService.onGet('api/common/navigation').reply(() => {
            // Fill compact navigation children using the default navigation
            // this._compactNavigation.forEach((compactNavItem) => {
            //     this._defaultNavigation.forEach((defaultNavItem) => {
            //         if ( defaultNavItem.id === compactNavItem.id )
            //         {
            //             compactNavItem.children = cloneDeep(defaultNavItem.children);
            //         }
            //     });
            // });

            // // Fill futuristic navigation children using the default navigation
            // this._futuristicNavigation.forEach((futuristicNavItem) => {
            //     this._defaultNavigation.forEach((defaultNavItem) => {
            //         if ( defaultNavItem.id === futuristicNavItem.id )
            //         {
            //             futuristicNavItem.children = cloneDeep(defaultNavItem.children);
            //         }
            //     });
            // });

            // // Fill horizontal navigation children using the default navigation
            // this._horizontalNavigation.forEach((horizontalNavItem) => {
            //     this._defaultNavigation.forEach((defaultNavItem) => {
            //         if ( defaultNavItem.id === horizontalNavItem.id )
            //         {
            //             horizontalNavItem.children = cloneDeep(defaultNavItem.children);
            //         }
            //     });
            // });

            //console.log('::> ::> '+JSON.parse(localStorage.getItem('authenticatedData')).roleCategory);
            let data = [];
            switch (JSON.parse(localStorage.getItem('authenticatedData')).roleCategory) {
                case 'ADMIN_DOMINIO':
                    data = [
                        {
                            id: 'administracion',
                            title: 'ADMINISTRACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
                                {
                                    id: 'user',
                                    title: 'Usuarios',
                                    type: 'collapsable',
                                    icon: 'people',
                                    children: [
                                        {
                                            id: 'dominio',
                                            title: 'Dominios',
                                            type: 'basic',
                                            link: '/dominio/dominio',
                                            exactMatch: true,
                                            disabled: false,
                                        },
										{
                                            id: 'user',
                                            title: 'Usuarios',
                                            type: 'basic',
                                            link: '/usuario/usuario',
                                            exactMatch: true,
                                        },
										{
                                            id: 'organizacion',
                                            title: 'Organización',
                                            type: 'basic',
                                            link: '/organizacion/organizacion',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'role',
                                            title: 'Roles',
                                            type: 'basic',
                                            link: '/rol/rol',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'permiso',
                                            title: 'Permisos',
                                            type: 'basic',
                                            link: '/permiso/permiso',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'auditoriausuarios',
                                            title: 'Auditoría',
                                            type: 'basic',
                                            link: '/auditoriausuarios/auditoriausuarios',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                    ],
                                },
                            ],
                        },
                    ];
                  break;
                case 'ADMINISTRADOR':
                    data = [
                        {
                            id: 'ordentrabajo',
                            title: 'ÓRDENES DE TRABAJO',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'ordentrabajo',
                                    title: 'Órdenes de Trabajo',
                                    type: 'basic',
                                    icon: 'assessment',
                                    link: '/ordentrabajo/ordentrabajo',
                                    exactMatch: true,
                                },
								{
                                    id: 'nuevas',
                                    title: 'Solicitudes Nuevas',
                                    type: 'basic',
                                    icon: 'note_add',
                                    link: '/ordentrabajo/ordentrabajonuevas',
                                    exactMatch: true,
                                },
								{
                                    id: 'asignadas',
                                    title: 'Asignadas',
                                    type: 'basic',
                                    icon: 'assignment',
                                    link: '/ordentrabajo/ordentrabajoasignadas',
                                    exactMatch: true,
                                },
                                {
                                    id: 'diagnostico',
                                    title: 'Diagnóstico',
                                    type: 'basic',
                                    icon: 'build',
                                    link: '/ordentrabajo/ordentrabajodiagnostico',
                                    exactMatch: true,
                                },
								{
                                    id: 'pendientesaprobacion',
                                    title: 'Pendientes Aprobación',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrar',
                                    exactMatch: true,
                                },
                                {
                                    id: 'pendientesaprobacionentidad',
                                    title: 'Pendientes Aprobación Entidad',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrarentidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'Aprobadas',
                                    title: 'Aprobadas',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajoaprobado',
                                    exactMatch: true,
                                },
                                {
                                    id: 'enproceso',
                                    title: 'En Proceso',
                                    type: 'basic',
                                    icon: 'cached',
                                    link: '/ordentrabajo/ordentrabajoproceso',
                                    exactMatch: true,
                                },
								{
                                    id: 'listasparaentrega',
                                    title: 'Listas para Entrega',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajolistaentrega',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencerrada',
                                    title: 'Órdenes Cerradas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocerrada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencancelada',
                                    title: 'Órdenes Canceladas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocancelada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'facturas',
                                    title: 'Facturas',
                                    type: 'basic',
                                    icon: 'unarchive',
                                    link: '/ordentrabajo/facturas',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'reportes',
                            title: 'REPORTES',
                            type: 'group',
                            icon: 'apps',
                            children: [

								{
                                    id: 'dashboardsupervision',
                                    title: 'Tablero Supervisión',
                                    type: 'basic',
									icon: 'dashboard',
                                    link: '/dashboard/supervision',
                                    exactMatch: true,
                                },
								{
                                    id: 'dashboardentidad',
                                    title: 'Tablero Entidad',
                                    type: 'basic',
                                    icon: 'gamepad',
                                    link: '/dashboard/entidad',
                                    exactMatch: true,
                                },
								{
                                    id: 'dashboardtaller',
                                    title: 'Tablero Taller',
                                    type: 'basic',
                                    icon: 'memory',
                                    link: '/dashboard/taller',
                                    exactMatch: true,
                                },
                                {
                                    id: 'dashboardordentrabajo',
                                    title: 'Histórico Órdenes de Trabajo',
                                    type: 'basic',
                                    icon: 'description',
                                    link: '/dashboard/ordentrabajohistorico',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'configuracion',
                            title: 'CONFIGURACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
									id: 'vehiculo',
									title: 'Vehículos',
									type: 'basic',
                                    icon: 'directions_car',
									link: '/vehiculo/vehiculo',
									exactMatch: true,
                                },
                                {
                                    id: 'repuesto',
                                    title: 'Repuestos',
                                    type: 'collapsable',
                                    icon: 'handyman',
                                    children: [
                                        {
                                            id: 'marca',
                                            title: 'Marca',
                                            type: 'basic',
                                            link: '/marca/marca',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'serie',
                                            title: 'Serie',
                                            type: 'basic',
                                            link: '/serie/serie',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'tipovehiculo',
                                            title: 'Tipo Vehículo',
                                            type: 'basic',
                                            link: '/tipovehiculo/tipovehiculo',
                                            exactMatch: true,
                                        },
										{
                                            id: 'tiporepuesto',
                                            title: 'Tipo Repuesto',
                                            type: 'basic',
                                            link: '/tiporepuesto/tiporepuesto',
                                            exactMatch: true,
                                        },
										{
                                            id: 'sistema',
                                            title: 'Sistema',
                                            type: 'basic',
                                            link: '/sistema/sistema',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'subsistema',
                                            title: 'Subsistema',
                                            type: 'basic',
                                            link: '/subsistema/subsistema',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'repuesto',
                                            title: 'Repuestos',
                                            type: 'basic',
                                            link: '/repuesto/repuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'repuestosportipovehiculo',
                                            title: 'Repuesto por Tipo Vehículo',
                                            type: 'basic',
                                            link: '/repuestosportipovehiculo/repuestosportipovehiculo',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'servicio',
                                            title: 'Servicios',
                                            type: 'basic',
                                            link: '/servicio/servicio',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'serviciosportipovehiculo',
                                            title: 'Servicio Por Tipo Vehículo',
                                            type: 'basic',
                                            link: '/serviciosportipovehiculo/serviciosportipovehiculo',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionrepuesto',
                                            title: 'Cotización Repuestos',
                                            type: 'basic',
                                            link: '/cotizacionrepuesto/cotizacionrepuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionservicio',
                                            title: 'Cotización Servicio',
                                            type: 'basic',
                                            link: '/cotizacionservicio/cotizacionservicio',
                                            exactMatch: true,
                                        }
                                    ],
                                },
                                {
                                    id: 'parametrosdelsistema',
                                    title: 'Parámetros del Sistema',
                                    icon: 'category',
                                    type: 'basic',
                                    link: '/parametrouser/parametrouser',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'administracion',
                            title: 'ADMINISTRACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
                                {
                                    id: 'user',
                                    title: 'Usuarios',
                                    type: 'collapsable',
                                    icon: 'people',
                                    children: [
										{
                                            id: 'user',
                                            title: 'Usuarios',
                                            type: 'basic',
                                            link: '/usuario/usuario',
                                            exactMatch: true,
                                        },
										{
                                            id: 'organizacion',
                                            title: 'Organización',
                                            type: 'basic',
                                            link: '/organizacion/organizacion',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'categoriataller',
                                            title: 'Categoria Taller',
                                            type: 'basic',
                                            link: '/categoriataller/categoriataller',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'role',
                                            title: 'Roles',
                                            type: 'basic',
                                            link: '/rol/rol',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'permiso',
                                            title: 'Permisos',
                                            type: 'basic',
                                            link: '/permiso/permiso',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                        {
                                            id: 'auditoriausuarios',
                                            title: 'Auditoría',
                                            type: 'basic',
                                            link: '/auditoriausuarios/auditoriausuarios',
                                            exactMatch: true,
                                            disabled: false,
                                        },
                                    ],
                                },
                            ],
                        },
                        {
                            id: 'maestros',
                            title: 'Maestros',
                            type: 'collapsable',
                            icon: 'admin_panel_settings',
                            children: [
                                {
                                    id: 'entidad',
                                    title: 'Entidades',
                                    type: 'basic',
                                    link: '/entidad/entidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'entidadot',
                                    title: 'Entidades OT',
                                    type: 'basic',
                                    link: '/entidadot/entidadot',
                                    exactMatch: true,
                                },
                                {
                                    id: 'tallerot',
                                    title: 'Talleres OT',
                                    type: 'basic',
                                    link: '/tallerot/tallerot',
                                    exactMatch: true,
                                },
                                {
                                    id: 'categoriatallerrep',
                                    title: 'Categoria Taller Repuesto',
                                    type: 'basic',
                                    link: '/categoriatallerrep/categoriatallerrep',
                                    exactMatch: true,
                                    disabled: false,
                                },
                                {
                                    id: 'tipomantenimiento',
                                    title: 'Tipo Mantenimiento',
                                    type: 'basic',
                                    link: '/tipomantenimiento/tipomantenimiento',
                                    exactMatch: true,
                                    disabled: false,
                                },
                                {
                                    id: 'diasfestivos',
                                    title: 'Dias Festivos',
                                    type: 'basic',
                                    link: '/diasfestivos/diasfestivos',
                                    exactMatch: true,
                                    disabled: false,
                                },
                            ],
                        },
                        {
                            id: 'notificacion',
                            title: 'Notificación',
                            type: 'collapsable',
                            icon: 'chat',
                            children: [
                                {
                                    id: 'tema',
                                    title: 'Tema',
                                    type: 'basic',
                                    link: '/tema/tema',
                                    exactMatch: true,
                                },
                                {
                                    id: 'mensaje',
                                    title: 'Mensaje',
                                    type: 'basic',
                                    link: '/mensaje/mensaje',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'parametro',
                            title: 'Gestión Parámetros',
                            type: 'basic',
                            icon: 'category',
                            link: '/parametro/parametro',
                            exactMatch: true
                        },
                        {
                            id: 'archivo',
                            title: 'Gestión Archivos',
                            type: 'basic',
                            icon: 'perm_media',
                            link: '/archivo/archivo',
                            exactMatch: true
                        },
                        /*{
                            id: 'presupuesto',
                            title: 'Presupuesto',
                            type: 'basic',
                            icon: 'attach_money',
                            link: '/presupuesto/presupuesto',
                            exactMatch: true
                        },*/
                        {
                            id: 'contratos',
                            title: 'Contratos',
                            type: 'basic',
                            icon: 'import_contacts',
                            link: '/contratos/contratos',
                            exactMatch: true
                        },
                    ];
                  break;
                case 'SUPERVISOR':
                    data = [
                        {
                            id: 'ordentrabajo',
                            title: 'ÓRDENES DE TRABAJO',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'nuevas',
                                    title: 'Solicitudes Nuevas',
                                    type: 'basic',
                                    icon: 'note_add',
                                    link: '/ordentrabajo/ordentrabajonuevas',
                                    exactMatch: true,
                                },
								{
                                    id: 'asignadas',
                                    title: 'Asignadas',
                                    type: 'basic',
                                    icon: 'assignment',
                                    link: '/ordentrabajo/ordentrabajoasignadas',
                                    exactMatch: true,
                                },
                                {
                                    id: 'diagnostico',
                                    title: 'Diagnóstico',
                                    type: 'basic',
                                    icon: 'build',
                                    link: '/ordentrabajo/ordentrabajodiagnostico',
                                    exactMatch: true,
                                },
								{
                                    id: 'pendientesaprobacion',
                                    title: 'Pendientes Aprobación',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrar',
                                    exactMatch: true,
                                },
                                {
                                    id: 'pendientesaprobacionentidad',
                                    title: 'Pendientes Aprobación Entidad',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrarentidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'Aprobadas',
                                    title: 'Aprobadas',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajoaprobado',
                                    exactMatch: true,
                                },
                                {
                                    id: 'enproceso',
                                    title: 'En Proceso',
                                    type: 'basic',
                                    icon: 'cached',
                                    link: '/ordentrabajo/ordentrabajoproceso',
                                    exactMatch: true,
                                },
								{
                                    id: 'listasparaentrega',
                                    title: 'Listas para Entrega',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajolistaentrega',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencerrada',
                                    title: 'Órdenes Cerradas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocerrada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencancelada',
                                    title: 'Órdenes Canceladas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocancelada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'facturas',
                                    title: 'Facturas',
                                    type: 'basic',
                                    icon: 'unarchive',
                                    link: '/ordentrabajo/facturas',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'reportes',
                            title: 'REPORTES',
                            type: 'group',
                            icon: 'apps',
                            children: [

								{
                                    id: 'dashboardsupervision',
                                    title: 'Tablero Supervisión',
                                    type: 'basic',
									icon: 'dashboard',
                                    link: '/dashboard/supervision',
                                    exactMatch: true,
                                },
                                {
                                    id: 'dashboardordentrabajo',
                                    title: 'Histórico Órdenes de Trabajo',
                                    type: 'basic',
                                    icon: 'description',
                                    link: '/dashboard/ordentrabajohistorico',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'configuracion',
                            title: 'CONFIGURACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
									id: 'vehiculo',
									title: 'Vehículos',
									type: 'basic',
                                    icon: 'directions_car',
									link: '/vehiculo/vehiculo',
									exactMatch: true,
                                },
                                {
                                    id: 'repuesto',
                                    title: 'Repuestos',
                                    type: 'collapsable',
                                    icon: 'handyman',
                                    children: [
                                        {
                                            id: 'repuesto',
                                            title: 'Repuestos',
                                            type: 'basic',
                                            link: '/repuesto/repuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'servicio',
                                            title: 'Servicios',
                                            type: 'basic',
                                            link: '/servicio/servicio',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionrepuesto',
                                            title: 'Cotización Repuestos',
                                            type: 'basic',
                                            link: '/cotizacionrepuesto/cotizacionrepuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionservicio',
                                            title: 'Cotización Servicio',
                                            type: 'basic',
                                            link: '/cotizacionservicio/cotizacionservicio',
                                            exactMatch: true,
                                        },
                                    ],
                                },
                            ],
                        },
                        /*{
                            id: 'presupuesto',
                            title: 'Presupuesto',
                            type: 'basic',
                            icon: 'attach_money',
                            link: '/presupuesto/presupuesto',
                            exactMatch: true
                        },*/
                        {
                            id: 'parametro',
                            title: 'Gestión Parámetros',
                            type: 'basic',
                            icon: 'category',
                            link: '/parametrouser/parametrouser',
                            exactMatch: true
                        },
                    ];
                    break;
                case 'ENTIDAD':
                    data = [
                        {
                            id: 'ordentrabajo',
                            title: 'ÓRDENES DE TRABAJO',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'nuevas',
                                    title: 'Solicitudes Nuevas',
                                    type: 'basic',
                                    icon: 'note_add',
                                    link: '/ordentrabajo/ordentrabajonuevas',
                                    exactMatch: true,
                                },
								{
                                    id: 'asignadas',
                                    title: 'Asignadas',
                                    type: 'basic',
                                    icon: 'assignment',
                                    link: '/ordentrabajo/ordentrabajoasignadas',
                                    exactMatch: true,
                                },
                                {
                                    id: 'diagnostico',
                                    title: 'Diagnóstico',
                                    type: 'basic',
                                    icon: 'build',
                                    link: '/ordentrabajo/ordentrabajodiagnostico',
                                    exactMatch: true,
                                },
								{
                                    id: 'pendientesaprobacion',
                                    title: 'Pendientes Aprobación',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrar',
                                    exactMatch: true,
                                },
                                {
                                    id: 'pendientesaprobacionentidad',
                                    title: 'Pendientes Aprobación Entidad',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrarentidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'Aprobadas',
                                    title: 'Aprobadas',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajoaprobado',
                                    exactMatch: true,
                                },
                                {
                                    id: 'enproceso',
                                    title: 'En Proceso',
                                    type: 'basic',
                                    icon: 'cached',
                                    link: '/ordentrabajo/ordentrabajoproceso',
                                    exactMatch: true,
                                },
								{
                                    id: 'listasparaentrega',
                                    title: 'Listas para Entrega',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajolistaentrega',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencerrada',
                                    title: 'Órdenes Cerradas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocerrada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencancelada',
                                    title: 'Órdenes Canceladas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocancelada',
                                    exactMatch: true,
                                }
                            ],
                        },
                        {
                            id: 'reportes',
                            title: 'REPORTES',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'dashboardentidad',
                                    title: 'Tablero Entidad',
                                    type: 'basic',
                                    icon: 'gamepad',
                                    link: '/dashboard/entidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'dashboardordentrabajo',
                                    title: 'Histórico Órdenes de Trabajo',
                                    type: 'basic',
                                    icon: 'description',
                                    link: '/dashboard/ordentrabajohistorico',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'configuracion',
                            title: 'CONFIGURACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
									id: 'vehiculo',
									title: 'Vehículos',
									type: 'basic',
                                    icon: 'directions_car',
									link: '/vehiculo/vehiculo',
									exactMatch: true,
                                },
                            ],
                        },
                    ];
                    break;
                case 'TALLER':
                    data = [
                        {
                            id: 'ordentrabajo',
                            title: 'ÓRDENES DE TRABAJO',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'asignadas',
                                    title: 'Asignadas',
                                    type: 'basic',
                                    icon: 'assignment',
                                    link: '/ordentrabajo/ordentrabajoasignadas',
                                    exactMatch: true,
                                },
                                {
                                    id: 'diagnostico',
                                    title: 'Diagnóstico',
                                    type: 'basic',
                                    icon: 'build',
                                    link: '/ordentrabajo/ordentrabajodiagnostico',
                                    exactMatch: true,
                                },
								{
                                    id: 'pendientesaprobacion',
                                    title: 'Pendientes Aprobación',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrar',
                                    exactMatch: true,
                                },
                                {
                                    id: 'pendientesaprobacionentidad',
                                    title: 'Pendientes Aprobación Entidad',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajopendienteaprobrarentidad',
                                    exactMatch: true,
                                },
                                {
                                    id: 'Aprobadas',
                                    title: 'Aprobadas',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajoaprobado',
                                    exactMatch: true,
                                },
                                {
                                    id: 'enproceso',
                                    title: 'En Proceso',
                                    type: 'basic',
                                    icon: 'cached',
                                    link: '/ordentrabajo/ordentrabajoproceso',
                                    exactMatch: true,
                                },
								{
                                    id: 'listasparaentrega',
                                    title: 'Listas para Entrega',
                                    type: 'basic',
                                    icon: 'assignment_turned_in',
                                    link: '/ordentrabajo/ordentrabajolistaentrega',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencerrada',
                                    title: 'Órdenes Cerradas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocerrada',
                                    exactMatch: true,
                                },
                                {
                                    id: 'ordencancelada',
                                    title: 'Órdenes Canceladas',
                                    type: 'basic',
                                    icon: 'assignment_late',
                                    link: '/ordentrabajo/ordentrabajocancelada',
                                    exactMatch: true,
                                }
                            ],
                        },
                        {
                            id: 'reportes',
                            title: 'REPORTES',
                            type: 'group',
                            icon: 'apps',
                            children: [
								{
                                    id: 'dashboardtaller',
                                    title: 'Tablero Taller',
                                    type: 'basic',
                                    icon: 'memory',
                                    link: '/dashboard/taller',
                                    exactMatch: true,
                                },
                                {
                                    id: 'dashboardordentrabajo',
                                    title: 'Histórico Órdenes de Trabajo',
                                    type: 'basic',
                                    icon: 'description',
                                    link: '/dashboard/ordentrabajohistorico',
                                    exactMatch: true,
                                },
                            ],
                        },
                        {
                            id: 'configuracion',
                            title: 'CONFIGURACIÓN',
                            type: 'group',
                            icon: 'apps',
                            children: [
                                {
                                    id: 'repuesto',
                                    title: 'Repuestos',
                                    type: 'collapsable',
                                    icon: 'handyman',
                                    children: [
                                        {
                                            id: 'repuesto',
                                            title: 'Repuestos',
                                            type: 'basic',
                                            link: '/repuesto/repuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'repuestosportipovehiculo',
                                            title: 'Repuesto por Tipo Vehículo',
                                            type: 'basic',
                                            link: '/repuestosportipovehiculo/repuestosportipovehiculo',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'servicio',
                                            title: 'Servicios',
                                            type: 'basic',
                                            link: '/servicio/servicio',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'serviciosportipovehiculo',
                                            title: 'Servicio Por Tipo Vehículo',
                                            type: 'basic',
                                            link: '/serviciosportipovehiculo/serviciosportipovehiculo',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionrepuesto',
                                            title: 'Cotización Repuestos',
                                            type: 'basic',
                                            link: '/cotizacionrepuesto/cotizacionrepuesto',
                                            exactMatch: true,
                                        },
                                        {
                                            id: 'cotizacionservicio',
                                            title: 'Cotización Servicio',
                                            type: 'basic',
                                            link: '/cotizacionservicio/cotizacionservicio',
                                            exactMatch: true,
                                        },
										
                                    ],
                                },
                            ],
                        },
                    ];
                    break;
              }

            // Return the response
            return [
                200,
                {
                    compact: cloneDeep(this._compactNavigation),
                    default: cloneDeep(data),
                    // default   : cloneDeep(this._defaultNavigation),
                    futuristic: cloneDeep(this._futuristicNavigation),
                    horizontal: cloneDeep(this._horizontalNavigation),
                },
            ];
        });
    }
}
