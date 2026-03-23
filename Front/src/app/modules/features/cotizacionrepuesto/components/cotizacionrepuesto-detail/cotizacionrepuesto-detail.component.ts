import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

import {Unidades, Cotizacionrepuesto, ShowDtoRepuesto } from '../../models/cotizacionrepuesto.model';
import { RepuestoService } from 'app/modules/features/repuesto/services/repuesto.service';

@Component({
  selector: 'app-cotizacionrepuesto-detail',
  templateUrl: './cotizacionrepuesto-detail.component.html',
  })
export class CotizacionrepuestoDetailComponent implements OnInit {

  constructor(  
    private formBuilder: FormBuilder,
    private repuestoService: RepuestoService,
    private router: Router,
    private route: ActivatedRoute) { }

    id!: number;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  repuesto: Cotizacionrepuesto;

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
      tipo: [null],
      unidad: [null],
      precioUnidad: [null],
      sistema: [null],
      subsistema: [null],
      porcentajeIva:[],
      periodoGarantia:[null],
      notas:[null],
      aprobado:[]
    }, );
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
    //Busca el registro
    this.findRepuesto();
    
  }
 
  /** Consulta la data del componente */
  findRepuesto() {
    if (this.id) {
      this.repuestoService.findRepuesto(this.id).subscribe({
        next: (data: Cotizacionrepuesto) => {
          this.dataForm.patchValue({ 
            ...data,
            tipo: data.tipo?.nombre,
            unidad: data.unidad,
            sistema: data.sistema?.nombre,
            subsistema: data.subsistema?.nombre,
           
          });
          this.repuesto = data;
          if(data.aprobado==true){
            this.dataForm.get('aprobado').setValue('Aprobado');
          }else{
            this.dataForm.get('aprobado').setValue('No Aprobado');
          }
        },
        error: (err) => {
          this.getMessageError(err);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/cotizacionrepuesto/cotizacionrepuesto']);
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
