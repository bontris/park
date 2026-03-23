import { Location } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ValidatorFn, Validators } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute, Router } from '@angular/router';
import { Contratos } from 'app/modules/features/contratos/models/contratos.model';
import { ContratosService } from 'app/modules/features/contratos/services/contratos.service';
import { Taller } from 'app/modules/features/taller/models/taller.model';
import { TallerService } from 'app/modules/features/taller/services/taller.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { ComboItem } from 'app/shared/models/common.model';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import {
    ActualizarOrdenTrabajo,
    OrdenTrabajo,
    ShowDtoOrdenTrabajo,
} from '../../models/ordentrabajo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { Tipomantenimiento } from 'app/modules/features/tipomantenimiento/models/tipomantenimiento.model';
import { TipomantenimientoService } from 'app/modules/features/tipomantenimiento/services/tipomantenimiento.service';

@Component({
    selector: 'app-actualizar-ordentrabajo',
    templateUrl: './actualizar-ordentrabajo.html',
})
export class ActualizarOrdenTrabajoComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private ordenTrabajoService: OrdenTrabajoService,
        private router: Router,
        private route: ActivatedRoute,
        private tallerService: TallerService,
        private location: Location,
        private contratoService:ContratosService,
        private tipoMantenimientoService: TipomantenimientoService,
    ) {
        super();
    }

    /** Id de la orden de trabajo */
    id!: number;

    /** Estados */
    estadoList: ComboItem[] = [];

    /** Lista de parametros */
    parametroList = [];

    /** Lista de tipo de parametros */
    parametroTypeList: ComboItem[] = [];

    parametroTypeSelect: string;

    tallerList: Taller[] = [];

    isAddMode!: boolean;

    isRequired!: boolean;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    ordenTrabajo: OrdenTrabajo;

    facturaRepuestos= [];
    facturaServicios= [];

    contratosList:Contratos[]
    tipoMantenimientoList:Tipomantenimiento[]

    /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para cargar COMBO */
    // estadoOtEnum = EstadoOt;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

        this.isAddMode = !this.id;

        // Consulta los datos necesarios para el formulario
        this.initForm();

        //Se inicializa el formulario
        this.createForm();
    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            nuevoEstado: ['', Validators.required],
            notas: [null],
            parametro1: [''],
            facturaRepuestos: [''],
            facturaServicios: [''],
            parametro2: [''],
            parametro3: [''],
        });

        this.parametroTypeList = [
            {
                label: 'Código Taller',
                value: 'tallerCode',
            },
        ];

        this.facturaRepuestos = [{
            label: 'Factura Repuestos',
            value: 'facturaRepuestos'
        }];

        this.facturaServicios = [{
            label: 'Factura Servicios',
            value: 'facturaServicios'
        }];

    }

    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {
        //Busca el registro
        this.findOrdenTrabajo();
        //Consulta los estados de la orden de trabajo
        this.getNuevosEstadoValidos();
        //Consulta los talleres
        this.findAllTaller();
        //Consulta los talleres
        this.findAllContratos();
        //Consulta los talleres
        this.findAllTipoMantenimiento();
    }

    goBack() {
        this.location.back();
        // this.router.navigate(['/ordentrabajo/ordentrabajo']);
    }

    onSubmit() {
        if (this.dataForm.invalid) {
            this.message('Formulario invalido', 'error');
            return;
        }
        this.saveData();
    }

    getSelectEstados() {
      console.log('getSelectEstados ' + this.dataForm.get('nuevoEstado').value);
        let estado = this.dataForm.get('nuevoEstado').value;
        if ( estado ) {
            switch ( estado ) {
                case 'ASIGNADA':
                    this.isRequired = true;
                    this.dataForm.get('parametro1').setValidators([Validators.required]);
                    this.dataForm.get('parametro2').setValidators([Validators.required]);
                    this.dataForm.get('parametro3').setValidators([Validators.required]);
                    this.parametroTypeSelect = 'ASIGNADA';
                    break;
                case 'FACTURADA':
                    this.isRequired = true;
                    this.dataForm.get('facturaRepuestos').setValidators([Validators.required]);
                    this.dataForm.get('facturaServicios').setValidators([Validators.required]);
                    this.parametroTypeSelect = 'FACTURADA';
                    break;
                default:
                    this.isRequired = false;
                    this.dataForm.get('parametro1').setValidators(null);
                    this.dataForm.get('parametro2').setValidators(null);
                    this.dataForm.get('parametro3').setValidators(null);
                    break;
            }
        } else {
            this.isRequired = false;
            this.dataForm.get('parametro1').setValidators(null);
            this.dataForm.get('parametro2').setValidators(null);
            this.dataForm.get('parametro3').setValidators(null);
        }

        console.log('isRequired ' + this.isRequired);
    }

    addParametro() {
        this.parametroList.push({ '': '' });
    }

    removeParametro(index: number) {
        this.parametroList.splice(index, 1);
    }

    findAllTaller() {
        this.tallerService.findAllTaller().subscribe({
            next: (data: Taller[]) => {
                console.log('findAllTaller ', JSON.stringify(data));
                this.tallerList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    findAllTipoMantenimiento() {
        this.tipoMantenimientoService.findAllTipoMantenimiento().subscribe({
            next: (data: Tipomantenimiento[]) => {
                console.log('findAllTipoMantenimiento ', JSON.stringify(data));
                this.tipoMantenimientoList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    findAllContratos() {
        this.contratoService.consultarContratos().subscribe({
            next: (data: Contratos[]) => {
                console.log('findAllContratos ', JSON.stringify(data));
                this.contratosList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    /***************************************************************************************************************
     *                                          Consultas
     **************************************************************************************************************/

    /** Consulta la data del componente */
    findOrdenTrabajo() {
        if (this.id) {
            this.ordenTrabajoService.findOrdenTrabajo(this.id).subscribe({
                next: (data: OrdenTrabajo) => {
                    this.dataForm.patchValue({
                        ...data,
                    });
                    this.ordenTrabajo = data;
                    console.log('findOrdenTrabajo ', JSON.stringify(data));
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        }
    }

    onSelectParametro(index: number, value: string) {
        console.log('onSelectParametro ' + value + ' index ' + index);
        this.parametroList.push({ value: '' });
        console.log(this.parametroList);
    }

    saveData() {
        console.log('saveData OrdenTrabajo 1**************');

        console.log(
            'this.dataForm.value -> nuevoEstado: ',
            this.dataForm.get('nuevoEstado').value
        );

        let parametros = {};
        console.log('estado::: '+this.parametroTypeSelect);
        if (this.parametroTypeSelect === 'ASIGNADA') {
            parametros = {
                tallerCode: this.dataForm.get('parametro1').value,
                contratoCode:this.dataForm.get('parametro2').value,
                tipoMantenimientoCode:this.dataForm.get('parametro3').value,
            };
        }else if(this.parametroTypeSelect === 'FACTURADA'){
            console.log('fac re : '+this.dataForm.get('facturaRepuestos').value);
            console.log('fac se : '+this.dataForm.get('facturaServicios').value);
            parametros = {
                facturaRepuestos: this.dataForm.get('facturaRepuestos').value,
                facturaServicios: this.dataForm.get('facturaServicios').value,
            };
        }


        let data: ActualizarOrdenTrabajo = {
            otId: this.id,
            nuevoEstado: this.dataForm.get('nuevoEstado').value,
            notas: this.dataForm.get('notas').value,
            parametros: parametros,
        };
        console.log('saveData OrdenTrabajo 2**************', data);
        let rutaIr='/ordentrabajo/ordentrabajo';
        /** Enrutamiento dependiendo de estado y rol */
        if (data.nuevoEstado === 'ASIGNADA' &&
            JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'SUPERVISOR') {
                rutaIr='/ordentrabajo/ordentrabajonuevas';

        } else if(data.nuevoEstado === 'ASIGNADA' &&
            JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'ENTIDAD') {
                rutaIr='/ordentrabajo/ordentrabajonuevas';

        } else if (data.nuevoEstado === 'DIAGNOSTICO' &&
        JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'TALLER') {
                rutaIr='/ordentrabajo/ordentrabajodiagnostico';

        } else if (data.nuevoEstado === 'PENDIENTE_APROBAR' &&
        JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'TALLER'){
                rutaIr='/ordentrabajo/ordentrabajopendienteaprobrar';

        } else if (data.nuevoEstado === 'APROBADO' &&
        JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'SUPERVISOR') {
                rutaIr='/ordentrabajo/ordentrabajopendienteaprobrar';

        }else if (data.nuevoEstado === 'EN_PROCESO' &&
        JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'TALLER') {
                rutaIr='/ordentrabajo/ordentrabajoproceso/edit/'+this.id;

        }else if (data.nuevoEstado === 'LISTO_PARA_ENTREGA' &&
        JSON.parse(localStorage.getItem('authenticatedData')).roleCategory === 'TALLER') {
                rutaIr='/ordentrabajo/ordentrabajolistaentrega';

        }else{
                rutaIr='/ordentrabajo/ordentrabajo';
        }
        this.ordenTrabajoService.actualizarOT(data).subscribe({
            next: (data: OrdenTrabajo) => {
                //this.router.navigate([rutaIr]);
                //this.router.navigate(['/ordentrabajo/ordentrabajo']);
                this.location.back();
                this.message('Orden de trabajo actualizada con éxito');
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    getNuevosEstadoValidos() {
        this.ordenTrabajoService.getNuevosEstadoValidos(this.id).subscribe({
            next: (data) => {
                console.log('getNuevosEstadoValidos ', data);
                this.estadoList = data;
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }
}
