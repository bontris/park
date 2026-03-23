import { Component, OnInit, Input, Output, OnDestroy } from '@angular/core';

// import { NGXLogger } from "ngx-logger";
import { FormControl } from '@angular/forms';
import { FilterController, SmnetDefaultSelector } from '../models/filter.model';

@Component({
  selector: 'app-filterinput',
  templateUrl: './filterinput.component.html',
})
export class FilterinputComponent implements OnInit, OnDestroy {

  /*********************************************** PROPIEDADES **************************************************/
  @Input() querySelector: string = "";
  @Input() optionSelected: FilterController;
  @Input() filterName: string = "";
  @Input() options: Array<FilterController>;

  toppings = new FormControl();
  filterSelected: SmnetDefaultSelector;
  isVisibleValue: boolean = true; //Muestra el campo en caso de no ser none
  filterIsNumeric: boolean = false;
  isVisibleValueTwo: boolean = false;
  value: string = "";
  value2: string = "";

  /*********************************************** CONSTRUCTOR **************************************************/
  constructor(
    // private logger: NGXLogger
  ) { }


  /************************************* COMPONENTES DE CICLO DE VIDA *******************************************/

  ngOnInit(): void {
    this.filterIsNumeric = false;
    for (let entry of this.optionSelected.filterOptions.entries()) {
      if (entry[0] == SmnetDefaultSelector.BETWEEN) {
        this.filterIsNumeric = true;
        return;
      }
    }
  }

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
    this.optionSelected.filterOptionValue = '';
    this.optionSelected.filterValue = Array<string>();

    if (this.filterSelected != undefined) {
      this.optionSelected.filterOptionValue = this.filterSelected['key'];
      this.isVisibleValue = this.filterSelected['key'] == SmnetDefaultSelector.NONE ? false : true;
      this.isVisibleValueTwo = this.filterSelected['key'] == SmnetDefaultSelector.BETWEEN ? true : false;
    }

    this.optionSelected.filterValue.push(this.value);
    if (!this.isVisibleValueTwo) {
      this.value2 = null;
    }
    if (this.value2 != null || this.value2 != undefined) {
      this.optionSelected.filterValue.push(this.value2);
    }
  }
}
