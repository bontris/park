import { Component, OnInit ,ViewChild} from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { MatTableDataSource } from '@angular/material/table';
import {SelectionModel} from '@angular/cdk/collections';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';

import { Vehiculo, ShowDtoVehiculo } from '../../models/vehiculo.model';
import { VehiculoService } from '../../services/vehiculo.service';
import { DatePipe } from '@angular/common';
import { Entidad } from 'app/modules/features/entidad/models/entidad.model';
import { EntidadService } from 'app/modules/features/entidad/services/entidad.service';
import { UserService } from 'app/core/user/user.service';
import { TipoVehiculoService } from '../../../tipovehiculo/services/tipovehiculo.service';
import { TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import {MatDialog, MatDialogRef, MAT_DIALOG_DATA} from '@angular/material/dialog';
import { DialogOTipoVehiculoDialog } from '../seleccion-tipovehiculo-dialog/dialog-list-tipovehiculo.component';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { identity } from 'lodash';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
    selector: 'app-vehiculo-form',
    templateUrl: './vehiculo-form.component.html',
    providers: [DatePipe],
})
export class VehiculoFormComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private vehiculoService: VehiculoService,
        private entidadService: EntidadService,
        public userService: UserService,
        private tipoVehiculoService: TipoVehiculoService,
        private router: Router,
        private route: ActivatedRoute,
        public dialog: MatDialog,
        private entidadotService: EntidadotService
    ) {
        super();
    }

    id!: number;

    isAddMode!: boolean;

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;
    /** Lista de entidades */
    entidadList: Entidad[] = [];

    /** entidad seleccionado */
    entidadSelectValue: Entidad;

    /**temporal  */
    /** Contendra la configuracion de los campos por los que se van a realizar la busqueda avanzada */
    filters = new Array<FilterController>();

    /** Realiza la paginacion de la tabla */
    pagination: SmPagination;

    /** Indice de la pagina */
    pageIndex: string = '0';

    /** Numero de registros por pagina */
    pageSize: string = '10';

    /** Total de registros */
    totalRecords: string = '0';

    /** Indica el orden de los datos por direccion y por campo */
    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    valueFilter: string = null;

    /** Indica si el campo entidad es seleccionable (solo para rol ADMINISTRADOR) */
    isSelectedVehiculo: boolean = false;
    vehiculo: Vehiculo;
    idEntidadId: number;
    isDisabled: boolean = true;

    /**---- */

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

        //Se consultan los permisos del usuario
        this.getPermissionRole();
    }

    getRoleCategory() {
        //console.log('getRoleCategory: '+JSON.parse(localStorage.getItem('authenticatedData')).roleCategory);
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    getEntidadIdEnCoreEntidad() {
        //console.log('getEntidadIdEnCoreEntidad : '+JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreEntidad);
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreEntidad;
    }

    getPermissionRole() {
        //console.log('getPermissionRole');
        if (this.getRoleCategory() === 'ADMINISTRADOR' || this.getRoleCategory() === 'SUPERVISOR') {
            this.isSelectedVehiculo = true;
            this.isDisabled = false;
        } else {
            this.isSelectedVehiculo = false;
            if(this.isAddMode)
                this.findEntidad(this.getEntidadIdEnCoreEntidad());
        }
        this.findAllEntidad();

    }



    getFilterByRole() {
      let filtersInt = new Array<FilterController>();
      let arrayOptions = this.getArraySelector();

      //Se consulta todos los talleres (este es para los filtros)
      // if (this.getRoleCategory() === 'ADMINISTRADOR') {
      //     // this.findAllTaller();
      // } else
    //   if (this.getRoleCategory() === 'TALLER') {
    //       // this.findTaller(this.getTallerIdEnCoreOT());
    //       filtersInt.push(
    //           new FilterController('Taller', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'tallerId', false,
    //               [this.getTallerIdEnCoreOT()], SmnetDefaultSelector.EQUALS)
    //       );
    //   } else
      if( this.getRoleCategory() === 'ENTIDAD' ) {
          filtersInt.push(
              new FilterController('Entidad', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'entidadId', false,
                  [this.getEntidadIdEnCoreEntidad()], SmnetDefaultSelector.EQUALS)
          );
      }

      //Se copia los valores del this.filters al filtersInt
      this.filters.forEach(element => {
          filtersInt.push(element);
      });
      console.log('search filtersInt ', JSON.stringify(filtersInt));
      return filtersInt;

  }



    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            placa: [null, Validators.required],
            entidad: [null, Validators.required],
            alias: [null],
            marca: [null],
            serie: [null],
            modelo: [null],
            claseVehiculo: [null],
            tipoCombustible: [null],
            activo: [null],
            // creacion: [null],
            inicioServicio: [null],
            finServicio: [null],
            observaciones: [null],
        });
    }

    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {

        /** await 250 */
        this.delay(200).then(any=>{
        //Busca el registro
        this.findVehiculo();;
    }   );
        
    }

    goBack() {
        this.router.navigate(['/vehiculo/vehiculo']);
    }

    onSubmit() {
        if (this.dataForm.invalid) {
            this.message('Formulario invalido', 'error');
            return;
        }
        this.saveData();
    }

    /***************************************************************************************************************
     *                                          Consultas
     **************************************************************************************************************/

    findEntidad(id: number){
        this.entidadService.findEntidad(id).subscribe({
            next: (data: Entidadot) => {
                //console.log('data ' + JSON.stringify(data));
                this.dataForm.get('entidad').setValue(data);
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

    /** Consulta la data del componente */
    findVehiculo() {
        if (this.id) {
            this.vehiculoService.findVehiculo(this.id).subscribe({
                next: (data: Vehiculo) => {
                    this.dataForm.patchValue({
                        ...data,
                        entidad: data.entidad?.nombre,
                    });
                    this.vehiculo = data;

                    const entidadSelect = this.entidadList.find(
                        (item) => item.id == data.entidad.id
                    );
                    console.log('entidadSelect : '+entidadSelect);
                    this.dataForm.get('entidad').setValue(entidadSelect);

                   /* this.idEntidadId = this.vehiculo.entidad.id;
                    this.findEntidad(this.idEntidadId);*/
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

    saveData() {
        console.log('saveData Vehiculo **************');
        if (this.isAddMode) {
            this.vehiculoService.saveVehiculo(this.dataForm.value).subscribe({
                next: (data: Vehiculo) => {
                    this.router.navigate(['/vehiculo/vehiculo']);
                    this.message('Registro creado con éxito');
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        } else {
            this.vehiculoService
                .updateVehiculo(this.id, this.dataForm.value)
                .subscribe({
                    next: (data: Vehiculo) => {
                        this.message('Registro actualizado con éxito');
                        this.router.navigate(['/vehiculo/vehiculo']);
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
    /** Busca todos las entidades */
    findAllEntidad() {
        console.log('findAllEntidad..');
        let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.entidadService.findEntriesEntidad(listPageParameter).subscribe({
            next: (data: Entidad[]) => {
                // console.log('data consultada '+ JSON.stringify(data));
                this.entidadList = data;
                //Se inicializa el dataSource
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }
    element: any;
    listTipoVehiculo() {
        const dialogRef = this.dialog.open(DialogOTipoVehiculoDialog, {
            width: '650px',
            // data: {name: this.name, animal: this.animal},
        });

        dialogRef.afterClosed().subscribe((result) => {
            console.log('The dialog was closed');
            this.element = result;

            this.dataForm.get('marca').setValue(this.element?.marca.codigo);
            this.dataForm.get('serie').setValue(this.element?.serie.codigo);
            this.dataForm.get('modelo').setValue(this.element?.modelo);
            this.dataForm.get('claseVehiculo').setValue(this.element?.clase);
            this.dataForm
                .get('tipoCombustible')
                .setValue(this.element?.tipoCombustible);
        });
    }
    async delay(ms: number) {
        await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
      }
}
