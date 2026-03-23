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
import { RepuestoService } from 'app/modules/features/repuesto/services/repuesto.service';
import { Repuesto } from 'app/modules/features/repuesto/models/repuesto.model';
import { ServicioService } from 'app/modules/features/servicio/services/servicio.service';
import { Servicio } from 'app/modules/features/servicio/models/servicio.model';

@Component({
  selector: 'app-servicios-dialog',
  templateUrl: './servicios-dialog.component.html',
  styleUrls: ['./servicios-dialog.component.scss']
})
export class ServiciosDialogComponent extends Base implements OnInit {

  constructor(
    public dialogRef: MatDialogRef<ServiciosDialogComponent>,

    public userService: UserService,
    private servicioService: ServicioService,
    private formBuilder: FormBuilder
    ) { super(); }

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
dataList: Servicio[] = new Array();

/** Fuente de datos para la tabla de datos */
dataSource = new MatTableDataSource<Servicio>();

displayedColumns: string[] = ['codigo', 'nombre'];

/** Whether the number of selected elements matches the total number of rows. */

/** METODO QUE SE EJECUTA AL CAMBIAR DE PAGINA */
pageChange($event) {
this.pageIndex = $event.pageIndex;
this.pageSize = $event.pageSize;
this.totalRecords = String(this.getTotalData());
this.searchServicios();
}
applyFilter(event: Event) {
    
    const filterValue = (event.target as HTMLInputElement).value;
    console.log('applyFilter...' + filterValue);
    this.valueFilter=filterValue;
    this.searchServicios();
    this.getTotalData()
   
}

 
  ngOnInit(): void {
    this.filtersSetting();
    this.searchServicios();
    //Obtiene la cantidad total de registros
    this.totalRecords = String(this.getTotalData());
    
  }

  
selectRow(element) {
    console.log('selectRow:::::.. ' + JSON.stringify(element));
    this.dialogRef.close(element);
}

searchServicios() {
  let listPageParameter = this.searchData(
      this.filters,
      this.getPagination(this.pageIndex, this.pageSize, this.sortColumn),
      this.userService.getHeader(),
      this.valueFilter
  );

  this.servicioService
      .findEntriesServicio(listPageParameter)
      .subscribe({
          next: (data: Servicio[]) => {
              // console.log('data consultada '+ JSON.stringify(data));
              this.dataList = data;
              //Se inicializa el dataSource
              this.dataSource = new MatTableDataSource<Servicio>(
                  data
              );
          },
          error: (err) => {
              this.dataList = [];
              this.dataSource = new MatTableDataSource<Servicio>([]);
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
  this.servicioService
      .countServicio(listPageParameter)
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

filtersSetting(): void {
    let booleanOptions = this.getBooleanSelector();
    

  this.filters = new Array<FilterController>();
  this.filters.push(
    new FilterController('aprobado', booleanOptions, null, FilterTypeOptions.INPUT, 'aprobado', false,
        ['true'], SmnetDefaultSelector.EQUALS)
);
}
}

