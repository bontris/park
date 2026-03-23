import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';
import { Marca } from '../../../marca/models/marca.model';
import { MarcaService } from 'app/modules/features/marca/services/marca.service';

import { Serie, ShowDtoSerie } from '../../models/serie.model';
import { SerieService } from '../../services/serie.service';

//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

@Component({
  selector: 'app-serie-form',
  templateUrl: './serie-form.component.html'
})
export class SerieFormComponent extends Base implements OnInit {

  constructor(
    private formBuilder: FormBuilder,
    private serieService: SerieService,
    private router: Router,
    private route: ActivatedRoute,
    private marcaService: MarcaService,
  ) { 
  	super();
  }


  id!: number;
  
  isAddMode!: boolean;
  
  /** Grupo del formulario de los campos del componente*/
  dataForm!: FormGroup;

  /** Lista de marcas */
  marcaList: Marca[] = [];

  /** Marca seleccionado */
  marcaSelectValue: Marca;
  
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
            nombre: ['', Validators.required],
            codigo: [''],
            marca: [{}],
    });
  }

  /** Realiza las consultas iniciales al cargar el componente */
  initForm() {
//Busca todas las marcas
    this.findAllMarca();
    /** await 250 */
    this.delay(200).then(any=>{
    //Busca el registro
    this.findSerie();

    });
    
    
  }

  goBack() {
    this.router.navigate(['/serie/serie']);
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
  findSerie() {
    if (this.id) {
      this.serieService.findSerie(this.id).subscribe({
        next: (data: ShowDtoSerie) => {
          this.dataForm.patchValue({ 
            ...data,
          });
          const marcaSelect = this.marcaList.find(
            (item) => item.id == data.marca.id
        );
        this.dataForm.get('marca').setValue(marcaSelect);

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
    console.log('saveData Serie **************');
    if( this.isAddMode ) {
      this.serieService.saveSerie(this.dataForm.value)
      .subscribe( {
        next: (data: Serie) => {
          this.router.navigate(['/serie/serie']);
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
            this.serieService.updateSerie(this.id, this.dataForm.value).subscribe({
                next: (data: Serie) => {
                    this.message('Registro actualizado con éxito');
                    this.router.navigate(['/serie/serie']);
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
  /** Busca todos las marcas */
  findAllMarca() {
    console.log('findAllMarca..');
    this.marcaService.findAllMarca().subscribe({
        next: (data: Marca[]) => {
            this.marcaList = data;
        },
        error: (err) => {
            this.log(`Error ${JSON.stringify(err)}`, LoggingLevel.error);
            this.message(`${err.errorDescription}`, 'error');
        },
    });
}
async delay(ms: number) {
  await new Promise<void>(resolve => setTimeout(()=>resolve(), ms)).then(()=>console.log("Delay 250ms"));
}
   

}
