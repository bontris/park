import { Component, Inject, OnInit, Optional } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { Router, ActivatedRoute } from '@angular/router';
import { Entidadot } from 'app/modules/features/entidadot/models/entidadot.model';
import { DialogSeleccionarRepuestoDialog } from 'app/modules/features/ordentrabajo/components/seleccion-repuesto-dialog/dialog-list-repuesto.component';
import { OrdenTrabajo } from 'app/modules/features/ordentrabajo/models/ordentrabajo.model';
import { CategoriaPresupuesto, EstadoPresupuesto, ShowDtoPresupuesto, Presupuesto } from 'app/modules/features/presupuesto/models/presupuesto.model';
import { PresupuestoService } from 'app/modules/features/presupuesto/services/presupuesto.service';
import { Tallerot } from 'app/modules/features/tallerot/models/tallerot.model';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { extend } from 'lodash';
import { Contratos } from '../../models/contratos.model';

@Component({
  selector: 'app-form-presupuesto-dialog',
  templateUrl: './form-presupuesto-dialog.component.html',
  styleUrls: ['./form-presupuesto-dialog.component.scss']
})
export class FormPresupuestoDialogComponent extends Base implements OnInit {

  constructor(
    public dialogRef: MatDialogRef<DialogSeleccionarRepuestoDialog>,
    @Optional() @Inject(MAT_DIALOG_DATA) public data: any,
    private formBuilder: FormBuilder,
    private presupuestoService: PresupuestoService,
    private router: Router,
    private route: ActivatedRoute
  ) {
  	super();
  }


  id!: number;

  isAddMode!: boolean;

  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Objeto para guardar el ENUM CategoriaPresupuesto del campocategoria. Se utiliza para cargar COMBO */
  categoriaPresupuestoEnum = CategoriaPresupuesto;

  /** Objeto para guardar el ENUM EstadoPresupuesto del campoestado. Se utiliza para cargar COMBO */
  estadoPresupuestoEnum = EstadoPresupuesto;

  entidadList: Entidadot[];
  tallerList: Tallerot[];

  isEntidad: boolean=false;
  isTaller: boolean=false;

    /**
     * Metodo que se ejecuta al iniciar el componente se consulta la data
     */
    ngOnInit(): void {
      this.searchEntidadOT();
      this.searchTallerOT();
      console.log("data que llega::",this.data)
      if(this.data.length==2){
        this.id=this.data[1].id
        this.isAddMode =false;
      }else{
        this.isAddMode =true;
      }


	    //Se inicializa el formulario
      this.createForm();

        //Busca el registro
        this.initForm();

	    // Consulta los datos necesarios para el formulario





    }

  createForm() {
    this.dataForm = this.formBuilder.group({
      id: [],
            categoria: [null, Validators.required],
            estado: [null],
            entidad: [null],
            taller: [null],
            valorPresupuesto: [null],

            notas: [null],
            contrato:[this.data[0]]
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    this.delay(200).then(any=>{
     //Busca el registro
    this.findPresupuesto();
      });


    //TODO: SI EL FORMULARIO TIENE TABLAS DE MAESTROS REALIZAR EL SIGUIENTE CAMBIO:
    // Agregar async al metodo:      async initForm() {
    // Agregar los metodos de consulta. Ejemplo: await this.findAllRol();
  }

  goBack() {
    //this.router.navigate(['/presupuesto/presupuesto']);
    this.dialogRef.close();
  }

  onSubmit() {
    if (this.dataForm.invalid) {
      this.message('Formulario invalido');
      return;
    }
    this.saveData();
  }

  /***************************************************************************************************************
   *                                          Consultas
   **************************************************************************************************************/

  /** Consulta la data del componente */
  findPresupuesto() {
    if (this.id) {
      this.presupuestoService.findPresupuesto(this.id).subscribe({
        next: (data: Presupuesto) => {
          this.dataForm.patchValue({
            ...data,
            entidad:data.entidad,
            taller:data.taller
          });
          const entidadSelectValue = this.entidadList.find(
            (item) => item.id == data.entidad?.id
          );
          const tallerselect = this.tallerList.find(
            (item2) => item2.id == data.taller?.id
          );

          this.dataForm.get('entidad').setValue(entidadSelectValue);
          this.dataForm.get('taller').setValue(tallerselect);
         console.log( " this.dataForm.",this.dataForm.value)
          this.consultarCategoria(data.categoria);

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
    console.log('saveData Presupuesto **************');
    if( this.isAddMode ) {
      this.presupuestoService.savePresupuesto(this.dataForm.value)
      .subscribe( {
        next: (data: Presupuesto) => {
          this.message('Registro creado con éxito');
          this.dialogRef.close(data);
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
            this.presupuestoService.updatePresupuesto(this.id, this.dataForm.value).subscribe({
                next: (data: Presupuesto) => {
                    this.message('Registro actualizado con éxito');
                    this.dialogRef.close(data);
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

  searchEntidadOT() {
    this.presupuestoService.findAllEntidad().subscribe({
        next: (data: Entidadot[]) => {
           // console.log('data consultada searchEntidadOT: '+ JSON.stringify(data));
            this.entidadList = data;
            console.log('lista entidad : '+JSON.stringify(this.entidadList));
        },
        error: (err) => {
            this.entidadList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
  }

  searchTallerOT() {
    this.presupuestoService.findAllTaller().subscribe({
        next: (data: Entidadot[]) => {
             console.log('data consultada searchTallerOT: '+ JSON.stringify(data));
            this.tallerList = data;
        },
        error: (err) => {
            this.tallerList = [];
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
  }

  onChange($event: String){
    console.log('cambioCategoria :'+$event);
    if( this.isAddMode ) {
      if($event == 'ENTIDAD'){
      this.isEntidad = true;
      this.isTaller = false;
      }else if($event == 'TALLER'){
        this.isEntidad = false;
        this.isTaller = true;
      } else if($event == 'TALLER_ENTIDAD'){
        this.isEntidad = true;
        this.isTaller = true;
      } else {
        this.isEntidad = false;
        this.isTaller = false;
      }
    }

  }

  consultarCategoria(categoria: String){
    console.log('consultarCategoria:::> '+categoria);
    if(categoria === 'ENTIDAD'){
      this.isEntidad = true;
      this.isTaller = false;
    }else if(categoria === 'TALLER'){
      this.isEntidad = false;
      this.isTaller = true;
    }else if(categoria === 'TALLER_ENTIDAD'){
      this.isEntidad = true;
      this.isTaller = true;
    }else{
      this.isEntidad = false;
      this.isTaller = false;
    }
  }

  async delay(ms: number) {
    await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
  }
}
