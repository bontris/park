import { Component, OnInit, ViewChild } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { ShowDtoRol } from '../../models/rol.model';
import { RolService } from '../../services/rol.service';
import {PermisorolService} from '../../services/permisorol.service';
import { Permisorol, PermisorolCode, PermisorolPermiso } from '../../models/permisorol.model';
import { MatTableDataSource } from '@angular/material/table';
import { LoggingLevel } from 'app/shared/common/common-service.common';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-rol-detail',
  templateUrl: './rol-detail.component.html'
})
export class RolDetailComponent implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private rolService: RolService,
    private permisorolService: PermisorolService,
    private router: Router,
    private route: ActivatedRoute
  ) { }


  id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
  /** Indica el orden de los datos por direccion y por campo */
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  sortColumn: { direction: string; active: string } = {
    direction: 'ASC',
    active: 'id',
  };   

  /** Indice de la pagina */
  pageIndex: string = '0';
  /** Numero de registros por pagina */
  pageSize: string = '100';
  /** Mostrar el contenedor del filtro dinamico */
  filterIsVisible: boolean = false;
  /** Valor del  filtro de busqueda este corresponde al input */
  valueFilter: string = null;

  dataList: Permisorol[] = new Array();
  dataSource = new MatTableDataSource<PermisorolCode>();
  displayedColumns: string[] = ['codigo'];
  
    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
	    this.id = this.route.snapshot.params['id'];
	
	    // Consulta los datos necesarios para el formulario
	    this.initForm();
	
	    //Se inicializa el formulario
	    this.createForm();   

    }
    
  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
      codigo: [null],
      nombre: [null],
      descripcion: [null],
      nivel: [null],
      ultimoCambio: [null],
      creacion: [null],
      categoria: [null],
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findRol();
    //Busca el permisos del Rol
    this.getPermisosRol();
  }
 
  /** Consulta la data del componente */
  findRol() {
    if (this.id) {
      this.rolService.findRol(this.id).subscribe({
        next: (data: ShowDtoRol) => {
          this.dataForm.patchValue({ 
            ...data
          });

        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/rol/rol']);
  }


  getPermisosRol() {
    if (this.id) {
      //console.log('getPermisosRol id:'+this.id);
      this.permisorolService.getPermisosRol(this.id).subscribe({
        next: (data: PermisorolPermiso[]) => {
          //console.log('data consultada '+ JSON.stringify(data));
          let dataCode: PermisorolCode[] = [];
          //console.log('dataCode: '+dataCode);
          let datos: PermisorolCode[]=[];
          if(data){
            for(let listaPermisoRol of data){
              //console.log('listaPermisoRol : '+listaPermisoRol.permisos);
              listaPermisoRol.permisos.forEach(e=> datos.push({'codigo':e}));
            }
            //console.log('datos: '+datos);
          }
          this.dataSource = new MatTableDataSource<PermisorolCode>(datos);
      },
      error: (err) => {
          this.dataList = [];
          this.dataSource = new MatTableDataSource<PermisorolCode>([]);
          this.getMessageError(`${err.errorDescription}`);
      },
      });
    }
  }

  /***************************************************************************************************************
   *                                          METODOS PARA LOS MENSAJES
   **************************************************************************************************************/

  /** Mensaje para los errores */
  getMessageError(message: string) {
    Swal.fire({
      title: message,
      icon: "error",
      timer: environment.timer,
      timerProgressBar: environment.timerProgressBar,
      showCancelButton: environment.showCancelButton,
      showConfirmButton: environment.showConfirmButton
    });
  }

}
