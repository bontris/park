import { Component, OnInit, Input, ViewChild, OnChanges, OnDestroy, DoCheck, AfterViewChecked, AfterContentChecked } from '@angular/core';
// import { NGXLogger, LoggerConfig } from 'ngx-logger';
import { FormControl } from '@angular/forms';
import { FilterinputComponent } from '../filterinput/filterinput.component';
import { FilterController, FilterTypeOptions, ListPageParameter, SmnetDefaultSelector, SmPagination } from '../models/filter.model';

@Component({
  selector: 'app-filterbase',
  templateUrl: './filterbase.component.html',
  styleUrls: ['./filterbase.component.css']
})

export class FilterbaseComponent implements OnDestroy {

  constructor(
    // private logger: NGXLogger
    ) {

  }


  @Input() options: Array<FilterController>;
  toppings = new FormControl();
  optionSelected: [FilterController];
  filterTypeSelected: Array<FilterTypeOptions>;
  auxFilter: Array<string> = new Array();
  @ViewChild('app-filterinput') filterInput: FilterinputComponent;
  isVisible: boolean = false;
  querySelector: string = "";
  value: string = "";


  /************************************* COMPONENTES DE CICLO DE VIDA *******************************************/
  ngOnDestroy() {
    // this.logger.debug('***** ngOnDestroy ******');
  
    this.options.forEach(element => {
        element.filterOptionValue = null;
        element.filterValue = null;
    });
  }
}
