import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UsuarioService } from 'app/modules/features/usuario/services/usuarioOriginal.service';
import { environment } from 'environments/environment';
import Swal from 'sweetalert2';

@Component({
    selector: 'app-example1',
    templateUrl: './example1.component.html',
    styleUrls: ['./example1.component.scss'],
})
export class Example1Component implements OnInit {
    constructor(
        private formBuilder: FormBuilder,
        private userService: UsuarioService,
        private router: Router,
        private route: ActivatedRoute
    ) {}

    id!: number;

    ngOnInit(): void {
        this.id = this.route.snapshot.params['id'];

        // Obtiene la ruta si es para agregar, editar o mirar un registro
        let path = this.route.snapshot.routeConfig['path'];

        //Se inicializa el formulario
        this.dataForm1 = this.formBuilder.group({
            id: [],
            code: ['', Validators.required],
            name: ['', Validators.required],
            description: [''],
        });
    }

    /** Indica como se abre el modal si es para guardar, para editar o para mostrar */
    createMode: string = '';

    /** Grupo del formulario de los campos del componente*/
    dataForm1: FormGroup;

    onSubmit() {
        if (this.dataForm1.invalid) {
            this.getMessage('Formulario invalido', 'error');
            return;
        }
        this.saveData();
    }

    saveData() {
        console.log('saveData');
        // this.userService.saveUser(this.dataForm1.value).subscribe(
        //   (data) => {
        //     this.getMessage('Se guardo correctamente', 'success');
        //     // this.router.navigate(['user/role']);
        //   },
        //   (error) => {
        //     this.getMessage('Error al guardar', 'error');
        //   }
        // );
    }

    getMessage(message: string, type: string) {
        Swal.fire({
            title: message,
            timer: 3000,
            // title: `Error en el metodo search. Tipo de error ${JSON.stringify(err)} `,
            // timer: environment.timer,
            // timerProgressBar: environment.timerProgressBar,
            // showCancelButton: environment.showCancelButton,
            // icon: "error",
            // showConfirmButton: environment.showConfirmButton
        });
    }
}
