/********** CLASE QUE SE ENCARGA DE CONTROLAR LOS FILTROS SUS TIPOS DE FILTROS LA DATA QUE VA A MOSTRAR ***********/
export class FilterController {
    filterName: string; //Nombre del filtro
    filterOptions: Map<SmnetDefaultSelector, string>; //Opciones de filtros por cada tipo
    secondFilterDisplay?: [boolean];
    secondFilterOptions?: [any];
    typeOptions: Array<any>; //Muestra lista de los datos a consultar
    filterType: FilterTypeOptions; //Tipo de filtro (INPUT, CALENDAR, SELECT, MULTISELECT)
    querySelector: string; //Campo al que se le realiza el filtro
    selectorIsEnum: boolean;
    viewIsFilterVisible?: boolean;
    filterValue?: Array<string> = null; //Guarda los valores ingresados por lo que va a buscar
    filterOptionValue?: string = null; //Guarda la opcion del filtro por cual desea buscar el campo

    constructor(
        filterName: string,
        filterOptions: Map<SmnetDefaultSelector, string>,
        typeOptions: Array<any>,
        filterType: FilterTypeOptions,
        querySelector: string,
        selectorIsEnum: boolean,
        filterValue?: Array<string>,
        filterOptionValue?: string
    ) {
        this.filterName = filterName;
        this.filterOptions = filterOptions;
        this.typeOptions = typeOptions;
        // this.secondFilterDisplay = secondFilterDisplay;
        // this.secondFilterOptions = secondFilterOptions;
        this.filterType = filterType;
        this.querySelector = querySelector;
        this.selectorIsEnum = selectorIsEnum;

        if (filterValue) {
            this.filterValue = filterValue;
        }
        if (filterOptionValue) {
            this.filterOptionValue = filterOptionValue;
        }
        // this.viewIsFilterVisible = viewIsFilterVisible;
    }
}

/** **********************************************  INTERFACE ****************************************************/

/** VALORES PARA ENVIAR EN LOS TIPOS DE OPCIONES LOS VALORES A SELECCIONAR PARA REALIZAR CONSULTA DE FILTRO */
export interface DataFilterTypeOptionInterface {
    /** Codigo que se indica el valor a consultar */
    code: string;
    /** Mensaje de etiqueta que se muestra en el filtro  */
    message: string;
}

/** PAGINACION DE LAS TABLAS */
export interface SmPagination {
    /** Desplazamiento. Comienza en */
    offset: number;
    /** Numero entero positivo que indica el numero de registros por pagina */
    pageSize: number;
    /** Numero de la pagina. La primera pagina es 0 */
    pageNumber: number;
    /** Array con los campos a los que aplica el ordenamiento */
    sortField: Array<string>;
    /** Tipo de orden */
    sortOrder: string;
}

/** FILTRO QUE CONSTA DEL CAMPO UNA CONDICION PARA SU CONSuKTA Y SU VALOR */
export interface FilterItem {
    /** String que corresponde a un codigo del campo que se va a filtrar  */
    field: string;
    /** Codigo de Condicion logica para el filtrado: igual, contiene, mayor que, etc. */
    condition: string;
    /** Valor utilizado en el filtro */
    value: string;
}

export interface ListPageParameter {
    /** Configuracion de  una pagina de una vista de tabla WEB */
    pagination: SmPagination;
    /** Lista generica de filtros */
    filterList: Array<FilterItem>;
    /**Encabezado para realizar peticiones */
    header?: any;
}

/*************************************************  ENUMS *******************************************************/

/** TIPOS DE OPCIONES POR FILTROS */
export enum FilterTypeOptions {
    INPUT = 'input', //Para filtros de escritura
    SIMPLESELECT = 'simpleselect', //Para filtros de seleccion unica
    MULTIPLESELECT = 'multipleselect', //Para filtros de seleccion multiple
    CALENDAR = 'calendar', //Para filtros de fecha
}

/** VALORES POR DEFECTO PARA REALIZAR LOS FILTROS */
export enum SmnetDefaultSelector {
    TODAY = 'first_today',
    YESTERDAY = 'first_yesterday',
    LAST_WEEK = 'first_last_week',
    BETWEEN = 'first_between',
    EQUALS = 'first_equals',
    CONTAINS = 'first_contains',
    NOTCONTAINS = 'first_not_contains',
    ONEORMORE = 'first_one_or_more',
    NOTEQUALS = 'first_not_equals',

    NONE = 'none',
    CONTAIN = 'contains',
    NOT_CONTAIN = 'not_contains',
    EQUAL = 'equals',

    NOT_EQUALS = 'not_equals',
    MORE_THAN_OR_EQUAL = 'more_than_or_equal',
    LESS_THAN_OR_EQUAL = 'less_than_or_equal',
    LESS_THAN_A = 'less_than_a',
    MORE_THAN_A = 'more_than_a',
    IN_THE_PREVIOUS = 'in_the_previous',
    RANGE = 'range',

    THIS_WEEK = 'this_week',
    LAST_TWO_WEEKS = 'last_two_weeks',
    THIS_MONTH = 'this_month',
    LAST_MONTH = 'last_month',
    THIS_YEAR = 'this_year',
}
