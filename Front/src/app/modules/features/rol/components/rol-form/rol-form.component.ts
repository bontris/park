import {SelectionModel} from '@angular/cdk/collections';
import { Component, OnInit , ViewChild , AfterViewInit} from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLinkWithHref } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { MatListOption } from '@angular/material/list';
import { MatTableDataSource } from '@angular/material/table';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { CategoriaRol, Rol, ShowDtoRol } from '../../models/rol.model';
import { RolService } from '../../services/rol.service';
import { PermisorolService } from '../../services/permisorol.service';
import { Permiso, PermisoEstado } from 'app/modules/features/permiso/models/permiso.model';
import { UserService } from 'app/core/user/user.service';


import {
  DataFilterTypeOptionInterface,
  FilterController,
  FilterTypeOptions,
  SmPagination,
} from 'app/shared/lazydatamodel/models/filter.model';

import { Permisorol, PermisorolCode, PermisorolIdPermisoId, PermisorolPermiso } from '../../models/permisorol.model';
import { PermisoService } from 'app/modules/features/permiso/services/permiso.service';
import { MatAccordion } from '@angular/material/expansion';
import { ConsultaSuscripcionesNotificacionParameter, SuscripcionesNotification } from 'app/modules/features/notificacion/models/notificacion.model';
import { NotificacionService } from 'app/modules/features/notificacion/services/notificacion.service';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
@Component({
  selector: 'app-rol-form',
  templateUrl: './rol-form.component.html'
})
export class RolFormComponent extends Base implements OnInit, AfterViewInit {

  constructor(
    private formBuilder: FormBuilder,
    private rolService: RolService,
    private permisorolService: PermisorolService,
    private permisoService: PermisoService,
    public userService: UserService,
    private router: Router,
    private route: ActivatedRoute,
    private notificacionService: NotificacionService,
  ) {
  	super();
  }

  @ViewChild(MatAccordion) accordion: MatAccordion;

/**   BLOQUE PARA TRAER LISTA DE PERMISOS */

/** Indica el orden de los datos por direccion y por campo */
isAddMode2: boolean;
@ViewChild(MatSort) sort: MatSort;

sortColumn: { direction: string; active: string } = {
  direction: 'ASC',
  active: 'id',
};

/** Indice de la pagina */
pageIndex: string = '0';

/** Numero de registros por pagina */
pageSize: string = '1000';

/** Total de registros */
totalRecords: string = '0';

/** Mostrar el contenedor del filtro dinamico */
filterIsVisible: boolean = false;

/** Valor del  filtro de busqueda este corresponde al input */
valueFilter: string = null;

filters = new Array<FilterController>();

/** Lista de usuarios segun paginacion */
dataList: Permiso[] = new Array();

/** Fuente de datos para la tabla de datos */
dataSource = new MatTableDataSource<PermisoEstado>();

displayedColumns: string[] = ['codigo', 'descripcion', 'action'];
selection = new SelectionModel<Permiso>(true, []);

/** Lista de ENUMS de categoria  */
categoriaRolEnum = CategoriaRol;

/** Whether the number of selected elements matches the total number of rows. */

ngAfterViewInit() {
  console.log("entra a realizar la paginacion");
  //this.dataSource.paginator = this.paginator;
  this.dataSource.sort = this.sort;
}

applyFilter(event: Event) {
  const filterValue = (event.target as HTMLInputElement).value;
  this.dataSource.filter = filterValue.trim().toLowerCase();

  if (this.dataSource.paginator) {
    this.dataSource.paginator.firstPage();
  }
}

/**   FIN BLOQUE DE LISTA DE PERMISOS */



  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Lista de permisos */
  permisosList: Permiso[] = [];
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

      //Se inicializa lista de permisos
	    this.searchPermisos();

      //Obtiene la cantidad total de registros
      this.totalRecords = String(this.getTotalData());

    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            codigo: ['', Validators.required],
            nombre: ['', Validators.required],
            descripcion: [''],
            nivel: [0, Validators.required],
            categoria: [null, Validators.required],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findRol();

  }

  goBack() {
    this.router.navigate(['/rol/rol']);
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

   onGroupsChange(options: MatListOption[]) {
    // map these MatListOptions to their values
    console.log(options.map(o => o.value));
  }


  /** Consulta la data del componente */
  findRol() {
    if (this.id) {
      this.rolService.findRol(this.id).subscribe({
        next: (data: ShowDtoRol) => {
          this.dataForm.patchValue({
            ...data,
          });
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
    console.log('********* saveData Rol **************');
    if( this.isAddMode ) {
      this.rolService.saveRol(this.dataForm.value)
      .subscribe( {
        next: (data: Rol) => {
          this.router.navigate(['/rol/rol']);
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
            this.rolService.updateRol(this.id, this.dataForm.value).subscribe({
                next: (data: Rol) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/rol/rol']);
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

  getRoleCategory() {
    return JSON.parse(localStorage.getItem('authenticatedData')).roleCategory;
  }

  searchPermisos() {
    let listPageParameter = this.searchData(
        this.filters,
        this.getPagination(
            this.pageIndex,
            this.pageSize,
            this.sortColumn
        ),
        this.userService.getHeader(),
        this.valueFilter
    );

    this.permisoService.findEntriesPermiso(listPageParameter).subscribe({
        next: (data: PermisoEstado[]) => {
            this.dataList = data;
            //Se inicializa el dataSource
            this.dataSource = new MatTableDataSource<PermisoEstado>(data);
            if(!this.isAddMode){
                if (this.id) {
                  this.permisorolService.getPermisosRol(this.id).subscribe({
                    next: (data2: PermisorolPermiso[]) => {
                      this.findEstadoPermiso(data);
                  }
                  });
                }
            }
        },
        error: (err) => {
            this.dataList = [];
            this.dataSource = new MatTableDataSource<PermisoEstado>([]);
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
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
      this.permisoService.countPermiso(listPageParameter).subscribe({
          next: (data: string) => {
              this.totalRecords = data;
          },
          error: (err) => {
              this.totalRecords = '0';
              this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
              this.message(`${err.errorDescription}`, 'error');
          },
      });
  }

  findEstadoPermiso(datos: PermisoEstado[]){
    if(datos.length > 0){
      // console.log('********* findEstadoPermiso **************');
      // console.log(datos);
      for(let i=0;i<datos.length;i++){
        let permisorolIdPermisoId: PermisorolIdPermisoId;
        permisorolIdPermisoId = {
          rolId: this.id,
          permisoId: datos[i].id,
        }
        console.log(permisorolIdPermisoId);
        this.permisorolService.findPermisoIdRolId(permisorolIdPermisoId).subscribe({
          next: (data: Permisorol) => {
            if(data != null){
              datos[i].estado =  '1';
            } else {
              datos[i].estado =  '0';
            }
          },
          error: () => {
              datos[i].estado = '0';
          }
        });

      }
    }
  }

  /** Metodo de eliminar un registro */
  cambiarEstado( permisoEstado: PermisoEstado) {
    Swal.fire({
      title: 'Cambiar Estado',
      text: `¿Desea Cambiar el estado del Permiso?`,
      icon: 'question',
      showCancelButton: true,
      showConfirmButton: true,
      cancelButtonColor: '',
      confirmButtonText: 'Aceptar',
      confirmButtonColor: '#d33',
      cancelButtonText: 'Cancelar',
      reverseButtons: true
    }).then((result) => {
        if (result.value) {
          if(permisoEstado.estado === '0'){
            console.log('::: savePermisoRol :::');
            let permisorol: Permisorol;
            permisorol = {
              rol: this.dataForm.value,
              permiso: permisoEstado,
              id: null
            }
            this.permisorolService.savePermisoRol(permisorol).subscribe({
                next: (data: Permisorol) => {
                    this.message('Permiso agregado con éxito');
                    this.searchPermisos();
                },
                error: (err) => {
                    this.log(
                        `Error ${JSON.stringify(err)}`,
                        LoggingLevel.error
                    );
                    this.message(`${err.errorDescription}`, 'error');
                },
            });
          }else{
            console.log('::: eliminarPermisoRol :::');
            let permisorolIdPermisoId: PermisorolIdPermisoId;
            
            permisorolIdPermisoId = {
              rolId: this.dataForm.value.id,
              permisoId: permisoEstado.id,
            }
            this.permisorolService.findPermisoIdRolId(permisorolIdPermisoId).subscribe({
              next: (data: Permisorol) => {
                debugger
                //console.log("delete::: Permisorol : "+data.id);
                this.permisorolService.deletePermisoRol(data.id).subscribe({
                  next: (data) => {
                    this.message('Permiso eliminado con éxito');
                    this.searchPermisos();
                  },
                  error: (err) => {
                      this.log(
                          `Error ${JSON.stringify(err)}`,
                          LoggingLevel.error
                      );
                      this.message(`${err.errorDescription}`, 'error');
                  },
                });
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
      });
  }

}
