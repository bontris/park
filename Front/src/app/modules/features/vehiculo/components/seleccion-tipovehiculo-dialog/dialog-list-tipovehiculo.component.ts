import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialogRef } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { UserService } from 'app/core/user/user.service';
import { TipoVehiculo } from 'app/modules/features/tipovehiculo/models/tipovehiculo.model';
import { TipoVehiculoService } from 'app/modules/features/tipovehiculo/services/tipovehiculo.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector } from 'app/shared/lazydatamodel/models/filter.model';
import { Marca } from 'app/modules/features/marca/models/marca.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';
import { MatSelectChange } from '@angular/material/select';
import { FormBuilder, FormGroup } from '@angular/forms';
@Component({
    selector: 'app-vehiculo-form',
    templateUrl: './dialog-list-tipovehiculo.component.html',
    styleUrls: ['./dialog-list-tipovehiculo.component.scss'],
})
export class DialogOTipoVehiculoDialog extends Base implements OnInit {
    constructor(
        public dialogRef: MatDialogRef<DialogOTipoVehiculoDialog>,

        private tipoVehiculoService: TipoVehiculoService,
        public userService: UserService,
        private marcaService: MarcaService,
        private formBuilder: FormBuilder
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

    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    /** Lista de usuarios segun paginacion */
    dataList: TipoVehiculo[] = new Array();
    /** Lista de usuarios segun paginacion */
    marcaList: Marca[] = new Array();
    marcaFiltro: Marca;

    /** Fuente de datos para la tabla de datos */
    dataSource = new MatTableDataSource<TipoVehiculo>();

    displayedColumns: string[] = ['codigo', 'marca', 'serie', 'modelo'];

    /** Whether the number of selected elements matches the total number of rows. */

   /** METODO QUE SE EJECUTA AL CAMBIAR DE PAGINA */
   pageChange($event) {
    this.pageIndex = $event.pageIndex;
    this.pageSize = $event.pageSize;
    this.totalRecords = String(this.getTotalData());
    this.searchTipoVehiculo();
}
    applyFilter(event: Event) {
        console.log('entra a realizar la applyFilter');
        /*let data = this.dataList;
        //console.log("rta de dataSource----- " +JSON.stringify(data));
        this.dataSource.filterPredicate = function (data, filterValue) {
            console.log(
                'rta de filterPredicate----- ' +
                    data.marca.nombre
                        .trim()
                        .toLocaleLowerCase()
                        .indexOf(filterValue.trim().toLocaleLowerCase())
            );
            return (
                data.marca.nombre
                    .trim()
                    .toLocaleLowerCase()
                    .indexOf(filterValue.trim().toLocaleLowerCase()) != -1 ||
                data.serie.nombre
                    .trim()
                    .toLocaleLowerCase()
                    .indexOf(filterValue.trim().toLocaleLowerCase()) != -1 ||
                data.codigo
                    .trim()
                    .toLocaleLowerCase()
                    .indexOf(filterValue.trim().toLocaleLowerCase()) != -1
            );
        };*/

        const filterValue = (event.target as HTMLInputElement).value;
        console.log('applyFilter...' + filterValue);
        this.valueFilter= filterValue.trim();
        this.searchTipoVehiculo();
        this.totalRecords = String(this.getTotalData());

        /*if (this.dataSource.paginator) {
            this.dataSource.paginator.firstPage();
        }*/
    }

    applyEmpFilter(ob: MatSelectChange) {
        this.marcaFiltro = ob.value;

        console.log('marcaFiltro:::::= ' + JSON.stringify(ob.value));
        //var jsonString = JSON.parse(this.marcaFiltro);
        /*this.dataSource.filter = this.marcaFiltro.nombre;

        console.log('entra a realizar la applyEmpFilter');
        let data = this.dataList;
        //console.log("rta de dataSource----- " +JSON.stringify(data));
        this.dataSource.filterPredicate = function (data, filterValue) {
            console.log('rta de filterPredicateEmp----- ' + filterValue);
            return (
                data.marca.nombre.indexOf(filterValue.trim()) != -1 ||
                filterValue.trim() === 'TODAS'
            );
        };

        if (this.dataSource.paginator) {
            this.dataSource.paginator.firstPage();
        }*/
        let marcaid:string
        if (ob.value==undefined || ob.value.nombre==='TODAS' ){
             marcaid=null;
            
        }else{
             marcaid=this.marcaFiltro?.id.toString();
        }

        let stringOptions = this.getStringSelector();
        let arrayOptions = this.getArraySelector();
        this.filters=[(
            new FilterController('marcaId', arrayOptions, null, FilterTypeOptions.MULTIPLESELECT, 'marcaId', false,
                [marcaid], SmnetDefaultSelector.EQUALS)
        )];
        this.searchTipoVehiculo();
        this.totalRecords = String(this.getTotalData());
    }

    /**   FIN BLOQUE DE LISTA DE PERMISOS */
    //Se inicializa lista de permisos
    ngOnInit(): void {
        this.searchTipoVehiculo();

        //Obtiene la cantidad total de registros
        this.totalRecords = String(this.getTotalData());
        //Busca todas las marcas
        this.findAllMarcas();

        //Inicia el formulario para realizar el filtro de busqueda
        this.createForm();
    }

    createForm() {
        this.dataForm = this.formBuilder.group({
            marcas: [null],
        });
    }

    selectRow(element) {
        console.log('selectRow:::::.. ' + JSON.stringify(element));
        this.dialogRef.close(element);
    }

    searchTipoVehiculo() {
        let listPageParameter = this.searchData(
            this.filters,
            this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
            this.userService.getHeader(),
            this.valueFilter
        );

        this.tipoVehiculoService
            .findEntriesTipoVehiculo(listPageParameter)
            .subscribe({
                next: (data: TipoVehiculo[]) => {
                    // console.log('data consultada '+ JSON.stringify(data));
                    this.dataList = data;
                    //Se inicializa el dataSource
                    this.dataSource = new MatTableDataSource<TipoVehiculo>(
                        data
                    );
                },
                error: (err) => {
                    this.dataList = [];
                    this.dataSource = new MatTableDataSource<TipoVehiculo>([]);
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
            this.userService.getHeader(),
            this.valueFilter
        );
        this.tipoVehiculoService
            .countTipoVehiculo(listPageParameter)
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

    /** Busca todos las marcas */
    findAllMarcas() {
        console.log('findAllMarcas..');

        this.marcaService.findAllMarca().subscribe({
            next: (data: Marca[]) => {
              // console.log('data consultada '+ JSON.stringify(data));
                this.marcaList = data;
                this.marcaList.unshift({
                    nombre: 'TODAS',
                    codigo: 'TODAS',
                    id: 0,
                });
            },
            error: (err) => {
                this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
                this.message(`${err.errorDescription}`, 'error');
            },
        });
    }

    onCerrar(): void {
        this.dialogRef.close();
    }
}
