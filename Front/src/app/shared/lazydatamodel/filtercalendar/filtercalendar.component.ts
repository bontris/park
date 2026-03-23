import { Component, OnInit, Input, OnDestroy } from '@angular/core';
import { FormControl } from '@angular/forms';
// import { NGXLogger } from 'ngx-logger';

import { DatePipe } from '@angular/common';
import * as moment from "moment";
import * as zone from "moment-timezone";
import { environment } from "../../../../environments/environment";
import { FilterController, SmnetDefaultSelector } from '../models/filter.model';

@Component({
  selector: 'app-filtercalendar',
  templateUrl: './filtercalendar.component.html',
})
export class FiltercalendarComponent implements OnDestroy {

  /*********************************************** PROPIEDADES **************************************************/
  @Input() options: Array<FilterController>;
  @Input() querySelector: string = "";
  @Input() optionSelected: FilterController;
  @Input() filterName: string = "";

  filterSelected: SmnetDefaultSelector;
  startDate = new FormControl(new Date())//moment(moment.now()).format(' MMM d hh:mm:ss Z y ');
  endDate = new FormControl(new Date());
  isVisibleValue: boolean = false;


  /*********************************************** CONSTRUCTOR **************************************************/
  constructor( ) { }


  /************************************* COMPONENTES DE CICLO DE VIDA *******************************************/
  ngOnDestroy() {
    this.options.forEach(element => {
      if (this.optionSelected.querySelector == element.querySelector) {
        element.filterOptionValue = null;
        element.filterValue = null;
        return;
      }
    });
  }


  /*********************************************** METODOS **************************************************/

  handleValue() {
    this.isVisibleValue = this.filterSelected['key'] == SmnetDefaultSelector.BETWEEN ? true : false;

    this.optionSelected.filterOptionValue = '';
    this.optionSelected.filterValue = Array<string>();
    this.optionSelected.filterOptionValue = this.filterSelected['key'];

    this.optionSelected.filterValue.push(moment(this.startDate.value).format(`ddd MMM D H:m:s ${environment.nameZone} YYYY`));
    this.optionSelected.filterValue.push(moment(this.endDate.value).format(`ddd MMM D H:m:s ${environment.nameZone} YYYY`));
  }

}
