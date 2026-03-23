import { Injectable } from '@angular/core';
import { UserService } from 'app/core/user/user.service';
// import { LoggerService } from 'app/shared/services/logger.service';
import { environment } from 'environments/environment';
import {
    FilterController,
    FilterTypeOptions,
    ListPageParameter,
    SmnetDefaultSelector,
    SmPagination,
} from '../models/filter.model';

@Injectable({
    providedIn: 'root',
})
export class LazydatamodelService {
    constructor(
        private userService: UserService,
        // private logger: LoggerService
    ) {}

    /*************************************************  METODOS ****************************************************/

    /**
     * Metodo que se encarga de buscar los datos que corresponden al filtro
     * @param filters el filtro de cada campo a buscar
     * @param pagination valor de la paginacion de la tabla de cada componente
     */
    searchData(
        filters: Array<FilterController>,
        pagination: SmPagination,
        valueFilter: string = null
    ) {
        console.log(
            'Metodo searchData ' +
            environment.loggingLevelFilter + ' ' +
            JSON.stringify(filters) + ' ' +
            filters
        );
        const listPageParameter: ListPageParameter = {
            filterList: [],
            pagination: pagination !== undefined ? { ...pagination } : null,
            header: this.userService.getHeader(),
        };
        let value: string = '';
        for (const item of filters) {
            value = '';
            if (item.filterType !== FilterTypeOptions.MULTIPLESELECT) {
                value = '{"FILTER" : [';
                value = this.buildFilter(item, value);
                value += ']}';
            }

            if (item.filterType === FilterTypeOptions.MULTIPLESELECT) {
                value = '{"FILTER" : [[';
                value = this.buildFilter(item, value);
                value += ']]}';
            }

            listPageParameter.filterList.push({
                field: item.querySelector,
                condition:
                    item.filterOptionValue !== undefined
                        ? item.filterOptionValue
                        : null,
                value: value !== null ? value.toString() : null,
            });
            console.log(
                ' DATA ',
                environment.loggingLevelFilter,
                JSON.stringify(item),
                item.filterOptionValue
            );
        }

        listPageParameter.filterList.push({
            field: 'FILTER',
            condition: null,
            value: valueFilter,
        });
        return listPageParameter;
    }

    /**
     * Metodo encargado de construir el filtro por cada tipo, recorre el filtercontroller y va guardando el valor en un string
     * @param filter
     * @param value
     */
    private buildFilter(filter: FilterController, value: string): string {
        if (
            filter.filterValue !== undefined ||
            filter.filterOptionValue !== undefined
        ) {
            for (let i = 0; i < filter.filterValue?.length; i++) {
                value += '"' + filter.filterValue[i] + '"';
                if (
                    filter.filterValue.length > 1 &&
                    i < filter.filterValue.length - 1
                ) {
                    value += ', ';
                }
            }
        }
        return value;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR DE FECHA */
    getDateSelector() {
        let smnetDateSelector = new Map();
        smnetDateSelector.set(SmnetDefaultSelector.BETWEEN, 'Entre');
        smnetDateSelector.set(SmnetDefaultSelector.TODAY, 'Hoy');
        smnetDateSelector.set(SmnetDefaultSelector.YESTERDAY, 'Ayer');
        smnetDateSelector.set(SmnetDefaultSelector.THIS_WEEK, 'Esta semana');
        smnetDateSelector.set(
            SmnetDefaultSelector.LAST_WEEK,
            'La semana pasada'
        );
        smnetDateSelector.set(
            SmnetDefaultSelector.LAST_TWO_WEEKS,
            'Últimas dos semanas'
        );
        smnetDateSelector.set(SmnetDefaultSelector.THIS_MONTH, 'Este mes');
        smnetDateSelector.set(SmnetDefaultSelector.LAST_MONTH, 'El mes pasado');
        smnetDateSelector.set(SmnetDefaultSelector.THIS_YEAR, 'Este año');
        smnetDateSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDateSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR INPUT */
    getInputSelector() {
        // this.logger.debug('Metodo getInputSelector');
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR DE STRING O CARACTERES */
    getStringSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.CONTAINS, 'Contiene');
        smnetDefaultSelector.set(
            SmnetDefaultSelector.NOTCONTAINS,
            'No contiene'
        );
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR QUE SEA ARRAY */
    getArraySelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.ONEORMORE, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR BOOLEANO */
    getBooleanSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        return smnetDefaultSelector;
    }

    /** MAPEA LOS TIPOS DE FILTRO DEL SELECTOR NUMERICO */
    getNumericSelector() {
        let smnetDefaultSelector = new Map();
        smnetDefaultSelector.set(SmnetDefaultSelector.EQUALS, 'Igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NOTEQUALS, 'No es igual');
        smnetDefaultSelector.set(SmnetDefaultSelector.NONE, 'Ninguno');
        smnetDefaultSelector.set(
            SmnetDefaultSelector.MORE_THAN_OR_EQUAL,
            'Mayor que o igual'
        );
        smnetDefaultSelector.set(
            SmnetDefaultSelector.LESS_THAN_OR_EQUAL,
            'Menor que o igual'
        );
        smnetDefaultSelector.set(SmnetDefaultSelector.BETWEEN, 'Entre');
        return smnetDefaultSelector;
    }

    /** METODO ENCARGADO DE MAPEAR LA PAGINACION DE LA TABLA */
    getPagination(
        pageIndex: string,
        pageSize: string,
        sortColumn = { direction: 'desc', active: 'id' }
    ): SmPagination {
        let pagination: SmPagination = {
            offset: Number(pageIndex) * Number(pageSize),
            pageNumber: Number(pageIndex),
            pageSize: Number(pageSize),
            sortOrder: sortColumn.direction.toUpperCase(),
            sortField: [sortColumn.active],
        };
        return pagination;
    }
}
