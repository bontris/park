import { SelectionModel } from '@angular/cdk/collections';
import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatDialogRef } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { UserService } from 'app/core/user/user.service';
import { ShowDtoEntidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { EntidadotService } from 'app/modules/features/entidadot/services/entidadot.service';
import { CategoriaRol, CategoriaRolApi } from 'app/modules/features/rol/models/rol.model';
import { ShowDtoUsuario, Usuario } from 'app/modules/features/usuario/models/usuario.model';
import { UsuarioService } from 'app/modules/features/usuario/services/usuario.service';
import { Vehiculo } from 'app/modules/features/vehiculo/models/vehiculo.model';
import { VehiculoService } from 'app/modules/features/vehiculo/services/vehiculo.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';
// import { Observable } from 'rxjs/internal/Observable';

// import { Observable } from 'rxjs/internal/Observable';
// import 'rxjs/add/observable/forkJoin';
// import { forkJoin } from 'rxjs/internal/observable/forkJoin';
// import { of } from 'rxjs';


@Component({
    selector: 'app-dialogseleccionarvehiculodialog-form',
    templateUrl: 'dialog-ordentrabajo-create.component.html',
})
export class DialogSeleccionarVehiculoDialog extends Base implements OnInit {
    constructor(
        public dialogRef: MatDialogRef<DialogSeleccionarVehiculoDialog>,
        private vehiculoService: VehiculoService,
        public userService: UserService,
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private entidadotService: EntidadotService
    ) {
        super();
    }
    /**   BLOQUE PARA TRAER LISTA DE PERMISOS */

    /** Indica el orden de los datos por direccion y por campo */
    @ViewChild(MatPaginator) paginator: MatPaginator;
    @ViewChild(MatSort) sort: MatSort;

    sortColumn: { direction: string; active: string } = {
        direction: 'DESC',
        active: 'id',
    };

    /** Indice de la pagina */
    pageIndex: string = '0';

    /** Numero de registros por pagina */
    pageSize: string = '10';

    /** Total de registros */
    totalRecords: string = '0';

    /** Mostrar el contenedor del filtro dinamico */
    filterIsVisible: boolean = false;

    /** Valor del  filtro de busqueda este corresponde al input */
    valueFilter: string = null;

    filters = new Array<FilterController>();

    /** METODO QUE SE EJECUTA AL CAMBIAR DE PAGINA */
    pageChange($event) {
        this.pageIndex = $event.pageIndex;
        this.pageSize = $event.pageSize;
        this.totalRecords = String(this.getTotalData());
        this.searchVehiculo();
    }

    /** Lista de usuarios segun paginacion */
    dataList: Vehiculo[] = new Array();

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<Vehiculo>();

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    userApp: Usuario;

    displayedColumns: string[] = [
        'placa',
        'alias',
        'marca',
        //'serie',
        //'modelo',
        'claseVehiculo',
        'action',
    ];
    selection = new SelectionModel<Vehiculo>(true, []);
    /** Whether the number of selected elements matches the total number of rows. */

    ngAfterViewInit() {
        console.log('entra a realizar la paginacion');
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
    }

    applyFilter(event: Event) {
        const filterValue = (event.target as HTMLInputElement).value;
        console.log('applyFilterNormal...' + filterValue);
        this.valueFilter=filterValue;
        this.searchVehiculo();
        }   

 
    getRoleCategory() {
        return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
    }

    getUserId() {
        return JSON.parse(localStorage.getItem('authenticatedData')).userId;
    }

    getEntidadIdEnCoreOt() {
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreOT;
    }

    getEntidadIdEnCoreEntidad() {
        return JSON.parse(localStorage.getItem('authenticatedData')).entidadIdEnCoreEntidad;
    }

    getTallerIdEnCoreOT() {
        return JSON.parse(localStorage.getItem('authenticatedData')).tallerIdEnCoreOT;
    }

    /**   FIN BLOQUE DE LISTA DE PERMISOS */
    //Se inicializa lista de permisos
    ngOnInit(): void {
        let stringOptions = this.getStringSelector();
        console.log('data de taller en core ot ' + this.getRoleCategory());
        if( this.getRoleCategory() == CategoriaRolApi.ENTIDAD ) {
            let data = this.getEntidadIdEnCoreEntidad();
            this.filters.push(
                new FilterController('Entidad Id', stringOptions, null, FilterTypeOptions.MULTIPLESELECT, 'entidadId', false, [data], SmnetDefaultSelector.EQUALS ),
            );
        } else if( this.getRoleCategory() == CategoriaRolApi.TALLER ) {
            let data = this.getTallerIdEnCoreOT();
            this.filters.push(
                new FilterController('Taller Id', stringOptions, null, FilterTypeOptions.MULTIPLESELECT, 'tallerId', false, [data], SmnetDefaultSelector.EQUALS ),
            );
        }
        this.searchVehiculo();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());
    }

    getEntidadFilterPermissions() {

        // const usuario = this.usuarioService.findUsuario(this.getUserId());
        // const entidadId = this.entidadotService.findEntidad(usuario.entidadId);
        // forkJoin([
        //     of( this.findUsuario(this.getUserId()) ),
        //     of( this.findEntidad(this.getUserId()) ),
        // ]).subscribe(
        //     (data) => {
        //         console.log('data...' + JSON.stringify(data));
        //         console.log('DATOS ' + JSON.stringify(data[0]));

        //     }
        // );

    }

      /** Consulta la data del componente */
      findUsuario(id: number) {
        if (id) {
            this.usuarioService.findUsuario(id).subscribe({
                next: (data: Usuario) => {
                    console.log('entra a findUsuario ' + JSON.stringify(data));
                    this.userApp = data;
                },
                error: (err) => {
                    this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
        }
    }


      /** Consulta la data del componente */
  findEntidad(id: number) {
    if (id) {
      this.entidadotService.findEntidad(id).subscribe({
        next: (data: ShowDtoEntidadot) => {
          console.log('entra a findEntidad ' + JSON.stringify(data));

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

    onSelectRow(element) {
        this.dialogRef.close(element);
    }

    searchVehiculo() {
        let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );
        console.log('listPageParameter...' + JSON.stringify(listPageParameter));

        this.vehiculoService
            .findEntriesVehiculo(listPageParameter)
            .subscribe({
                next: (data: Vehiculo[]) => {
                    //console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<Vehiculo>(
                        data
                    );
                },
                error: (err) => {
                    this.dataList = [];
                    this.dataSource = new MatTableDataSource<Vehiculo>([]);
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }
    /** Cantidad de datos total */
    getTotalData() {
        let listPageParameter = this.searchData(
            this.filters,
            null,
            this.userService.getHeader()
        );
        this.vehiculoService
            .countVehiculo(listPageParameter)
            .subscribe({
                next: (data: string) => {
                    this.totalRecords = data;
                },
                error: (err) => {
                    this.totalRecords = '0';
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
    }

    onCerrar(): void {
        this.dialogRef.close();
    }
}
