import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { RolesGuardGuard } from 'app/modules/guards/roles-guard.guard';
import { ActualizarOrdenTrabajoComponent } from './components/actualizar-ordentrabajo/actualizar-ordentrabajo';
import { FormularioIngresoComponent } from './components/formulario-ingreso/formulario-ingreso.component';
import { OrdenTrabajoFormComponent } from './components/ordentrabajo-form/ordentrabajo-form.component';
import { OrdenTrabajoListComponent } from './components/ordentrabajo-list/ordentrabajo-list.component';
import { OrdenTrabajoCerradaListComponent } from './components/ordentrabajocerrada-list/ordentrabajocerrada-list.component';
import { OrdenTrabajoCanceladaListComponent } from './components/ordentrabajocancelada-list/ordentrabajocancelada-list.component';
import { OrdentrabajoProcesoWizardComponent } from './components/ordentrabajo-proceso/ordentrabajo-proceso.component';
import { OrdentrabajoEditarComponent } from './components/ordentrabajo-editar/ordentrabajo-editar.component';
import { OrdenTrabajoDetailComponent } from './components/ordentrabajo-detail/ordentrabajo-detail.component';
import { OrdenTrabajoNuevasListComponent } from './components/ordentrabajonuevas-list/ordentrabajonuevas-list.component';
import { OrdenTrabajoEnProcesoListComponent } from './components/ordentrabajoenproceso-list/ordentrabajoenproceso-list.component';
import { OrdenTrabajoAsignadasListComponent } from './components/ordentrabajoasignadas-list/ordentrabajoasignadas-list.component';
import { FormularioIngresoDetailComponent } from './components/formulario-ingreso-detail/formulario-ingreso-detail.component';
import { OrdenTrabajoPendienteAprobacionListComponent } from './components/ordentrabajopendienteaprobracion-list/ordentrabajopendienteaprobracion-list.component';
import { OrdenTrabajoListaEntregaListComponent } from './components/ordentrabajolistaentrega-list/ordentrabajolistaentrega-list.component';
import { FormularioSalidaComponent } from './components/formulario-salida/formulario-salida.component';
import { OrdenTrabajoAprobadoListComponent } from './components/ordentrabajoaprobado-list/ordentrabajoaprobado-list.component';
import { OrdenTrabajoDiagnosticoListComponent } from './components/ordentrabajodiagnostico-list/ordentrabajodiagnostico-list.component';
import { FormularioSalidaDetailComponent } from './components/formulario-salida-detail/formulario-salida-detail.component';
import { FacturaOrdenTrabajoComponent } from './components/factura-ordentrabajo/factura-ordentrabajo';
import { OrdentrabajopendienteaprobacionentidadListComponent } from './components/ordentrabajopendienteaprobacionentidad-list/ordentrabajopendienteaprobacionentidad-list.component';

const routes: Routes = [
    {
        path: 'ordentrabajo',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoListComponent,
            },
            {
                path: 'add',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoFormComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },
            {
                path: 'detail_formulario_salida/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaDetailComponent,
            }

        ],
    },
    {
        path: 'ordentrabajocerrada',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoCerradaListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            }
        ],
    },
    {
        path: 'ordentrabajocancelada',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoCanceladaListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            }
        ],
    },
    {
        path: 'ordentrabajonuevas',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoNuevasListComponent,
            },
            {
                path: 'add',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoFormComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            }

        ],
    },
    {
        path: 'ordentrabajoasignadas',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoAsignadasListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },

        ],
    },
    {
        path: 'ordentrabajoproceso',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoEnProcesoListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },

        ],
    },
    {
        path: 'ordentrabajoaprobado',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoAprobadoListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            }
        ],
    },
    {
        path: 'ordentrabajodiagnostico',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDiagnosticoListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },
            

        ],
    },
    {
        path: 'ordentrabajopendienteaprobrar',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoPendienteAprobacionListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            }
        ],
    },
    {
        path: 'ordentrabajolistaentrega',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoListaEntregaListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },
            {
                path: 'detail_formulario_salida/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaDetailComponent,
            }

        ],
    },
    {
        path: 'facturas',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: FacturaOrdenTrabajoComponent,
            },

        ],
    },
    {
        path: 'ordentrabajopendienteaprobrarentidad',
        canActivate: [RolesGuardGuard],
        children: [
            {
                path: '',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajopendienteaprobacionentidadListComponent,
            },
            {
                path: 'proceso/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoProcesoWizardComponent,
            },
            {
                path: 'edit/:id',
                canActivate: [RolesGuardGuard],
                component: OrdentrabajoEditarComponent,
            },
            {
                path: 'show/:id',
                canActivate: [RolesGuardGuard],
                component: OrdenTrabajoDetailComponent,
            },
            {
                path: 'ingreso_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoComponent,
            },
            {
                path: 'salida_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioSalidaComponent,
            },
            {
                path: 'actualizarot/:id',
                canActivate: [RolesGuardGuard],
                component: ActualizarOrdenTrabajoComponent,
            },
            {
                path: 'detail_formulario/:id',
                canActivate: [RolesGuardGuard],
                component: FormularioIngresoDetailComponent,
            },
            

        ],
    },


    
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule],
})
export class OrdenTrabajoRoutingModule {}
