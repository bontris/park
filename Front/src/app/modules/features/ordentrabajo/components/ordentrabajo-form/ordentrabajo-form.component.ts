import { Location } from '@angular/common';
import { Component, ComponentFactoryResolver, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { MatTableDataSource } from '@angular/material/table';
import {  ActivatedRoute, Router } from '@angular/router';
import { UserService } from 'app/core/user/user.service';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { FilterController, FilterTypeOptions, SmnetDefaultSelector, SmPagination } from 'app/shared/lazydatamodel/models/filter.model';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import { OrdenTrabajo, ShowDtoOrdenTrabajo } from '../../models/ordentrabajo.model';
import { OrdenTrabajoService } from '../../services/ordentrabajo.service';
import { DialogSeleccionarVehiculoDialog } from '../seleccion-vehiculo-dialog/dialog-ordentrabajo-create.component';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-ordentrabajo-form',
  templateUrl: './ordentrabajo-form.component.html'
})
export class OrdenTrabajoFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private ordenTrabajoService: OrdenTrabajoService,
    private router: Router,
    private route: ActivatedRoute,
    public dialog: MatDialog,
    public userService: UserService,
    private location: Location
  ) { 
  	super();
  }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;
  
  /** Objeto para guardar el ENUM EstadoOt del campoestado. Se utiliza para cargar COMBO */
  // estadoOtEnum = EstadoOt;
  
  activarBotonSave!: boolean;
  placaot: string;
  filters = new Array<FilterController>();
  filterIsVisible: boolean = false;
  valueFilter: string = null;
  dataList: OrdenTrabajo[] = new Array();
  dataSource = new MatTableDataSource<OrdenTrabajo>();
  pagination: SmPagination;
  pageIndex: string = '0';
  pageSize: string = '10';
  totalRecords: string = '0';
  sortColumn: { direction: string; active: string } = {
    direction: 'DESC',
    active: 'id',
  };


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
            placa: [null],
            marca: [null],
            modelo: [null],
            creacion: [null],
            usuarioCreacion: [null],
            estado: [null],
            descripcion: [null],
            taller: [null],
            formularioIngreso: [null],
            formularioSalida: [null],
            cierre: [null],
            notas: [null],
            totalCotizado: [null],
            totalCerrado: [null],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findOrdenTrabajo();
    
    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    this.location.back();
    // this.router.navigate(['/ordentrabajo/ordentrabajo']);
  }
  
  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido');
      return;
    }
    this.activarBotonSave = false;
    this.saveData();
  }
  
  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/ 
   
  /** Consulta la data del componente */
  findOrdenTrabajo() {
    if (this.id) {
      this.ordenTrabajoService.findOrdenTrabajo(this.id).subscribe({
        next: (data: ShowDtoOrdenTrabajo) => {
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
    console.log('saveData OrdenTrabajo **************');
    if( this.isAddMode ) {
      let data = {
        placa : this.dataForm.get('placa').value,
        descripcion : this.dataForm.get('descripcion').value,
      }
      console.log('saveData OrdenTrabajo **************', data);
      this.ordenTrabajoService.saveOrdenTrabajo(data)
      .subscribe( {
        next: (data: OrdenTrabajo) => {
          this.message('Registro guardado con orden trabajo: ' + data.id);
          this.router.navigate(['/ordentrabajo/ordentrabajo/show/'+data.id]);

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
            // this.ordenTrabajoService.updateOrdenTrabajo(this.id, this.dataForm.value).subscribe({
            //     next: (data: OrdenTrabajo) => {
            //         this.message('Registro actualizado con éxito');
            //         this.router.navigate(['/ordentrabajo/ordentrabajo']);
            //     },
            //     error: (err) => {
            //         this.log(
            //             `Error ${JSON.stringify(err)}`,
            //             LoggingLevel.error
            //         );
            //         this.message(`${err.errorDescription}`, 'error');
            //     },
            // });
      } 
  }  
   
  seleccionarVehiculo() {
    const dialogRef = this.dialog.open(DialogSeleccionarVehiculoDialog, { width: '90%', minWidth: '90vw', maxHeight: '85vh' });

    dialogRef.afterClosed().subscribe(result => {
        if(result) {
          this.buscarPlacaOT(result.placa);
          this.dataForm.get('placa').setValue(result.placa);
          this.dataForm.get('marca').setValue(result.marca);
          this.dataForm.get('modelo').setValue(result.modelo);
        }
    });
  }


  buscarPlacaOT(dato: string){
    this.placaot = dato;
      let listParameter = {
      field:'placa',
      value: this.placaot
    };
    this.ordenTrabajoService.validateFieldOrdenTrabajo(listParameter).subscribe({
      next: (data: any) => {

        console.log(data)
        if(!data.ok){
          this.message(data.errorDetail+' '+this.placaot ,'info');
          this.activarBotonSave = false;
        }else{
          this.activarBotonSave = true;
        }
    },
    error: (err) => {
        this.log(`Error ${JSON.stringify(err)}`,LoggingLevel.error);
        this.message(`${err.errorDescription}`, 'error');
    }
  })
  }

  getFilterPlaca(){
    let inputOptions = this.getInputSelector();
    let arrayOptions = this.getArraySelector();

    let filtersInt = new Array<FilterController>();

    this.filters.push(
        new FilterController(
            'Placa',
            inputOptions,
            null,
            FilterTypeOptions.INPUT,
            'placa',
            false,
            [this.placaot],
            SmnetDefaultSelector.EQUALS
        )
    );

    this.filters.push(
      new FilterController(
        'Estado', 
        arrayOptions, 
        null, 
        FilterTypeOptions.MULTIPLESELECT, 
        'estado', 
        false,
        ['CERRADA'],
        SmnetDefaultSelector.NOTEQUALS
      )
    );

    //Se copia los valores del this.filters al filtersInt
    this.filters.forEach((element) => {
      filtersInt.push(element);
    });

    return filtersInt;

  }


}
