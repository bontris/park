import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { ExampleService } from '../services/example.service';

@Component({
    selector: 'example',
    templateUrl: './example.component.html',
    encapsulation: ViewEncapsulation.None,
})
export class ExampleComponent implements OnInit {
    public responseData: string = '';

    /**
     * Constructor
     */
    constructor(private exampleService: ExampleService) {}

    ngOnInit() {
        console.log('ExampleComponent.ngOnInit');
        // this.exampleService.getData().subscribe((data) => {
        //     this.responseData += data;
        // });

        // this.exampleService.getAllUser().subscribe((data) => {
        //     console.log(data);
        // });
    }
}
