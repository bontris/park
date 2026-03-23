import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Base, LoggingLevel } from 'app/shared/common/common-service.common';
import { ShowDtoUsuario } from '../../models/usuario.model';
import { UsuarioService } from '../../services/usuarioOriginal.service';

@Component({
    selector: 'app-usuario-detalle',
    templateUrl: './usuario-detalle.component.html',
})
export class UsuarioDetalleComponent extends Base implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private usuarioService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute
    ) {
      super();
    }
    /** Id del registro a consultar */
    id!: number;
    /** Grupo del formulario de los campos del componente*/
    dataForm!: FormGroup;

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

        // Consulta los datos necesarios para el formulario
        this.initForm();

        //Se inicializa el formulario
        this.createForm();
    }

    /** Realiza las consultas iniciales al cargar el componente */
    initForm() {
        //Busca el usuario
        this.getFindUsuario();
    }

    /** Se inicializa el formulario pero sin ningún tipo de validador */
    createForm() {
        this.dataForm = this.formBuilder.group({
            id: [],
            email: [''],
            nombre: [''],
            apellidos: [''],
            celular: [null],
            password: [''],
            rol: [''],
            habilitar: [false],
            forcePassword: [false],
        });
    }

    /** Consulta la data del componente */
    getFindUsuario() {
        if (this.id) {
            this.usuarioService.findUsuario(this.id).subscribe({
                next: (data: ShowDtoUsuario) => {
                    this.dataForm.patchValue({
                        ...data,
                        rol: data.rol?.nombre,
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

    goBack() {
        this.router.navigate(['/user/user']);
    }
}
