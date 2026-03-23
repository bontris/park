// This file can be replaced during build by using the `fileReplacements` array.
// `ng build --prod` replaces `environment.ts` with `environment.prod.ts`.
// The list of file replacements can be found in `angular.json`.

import { LoggingLevel } from "app/shared/common/common-service.common";


export const environment = {
    production: true,
    grantType: 'client_credentials',
    apiUrlSmSecurtity: '/api/v2/seg',
    apiUrlSmpaSeguridad: '/api/v1/seg',
    API_URL_SMPASEGURIDAD: '/api/v1/seg',
    API_URL_ENTIDADES: '/api/v1/ent',
    API_URL_REPUESTOS: '/api/v1/rep',
    API_URL_SMPAREPUESTOS: '/api/v1/rep',
    API_URL_SMPAPARAMETROS:'/api/v1/par',
    API_URL_SMPAOT: '/api/v1/ot',
    API_URL_SMPAMEDIA: '/api/v1/media',
    API_URL_AUTH_SMPAREPORTES: '/api/v2/repo',
    API_URL_SMPAREPORTES: '/api/v1/repo',
    apiUrlSmUser: '',
    recaptcha: {
        siteKey: '6Le6WsceAAAAAFdZ4nK8S05Eco_tifNzxyfQRR08',
        available: false
    },

    // Tiempo de ejecución automatica de refrescamiento de la pagina en milisegundos
    timerPoll: 30000,

    //SWEETALERT
    showConfirmButton: false,
    timerProgressBar: true,
    showCancelButton: false,
    timer: 4000,

    maxixumRecordsExport: 5000,

    //MODO DE CREACIÓN DE LAS RUTAS
    createMode: {
        urlAdd: 'add',
        urlEdit: 'edit',
        urlShow: 'show',
        create: 'create',
        edit: 'edit',
        show: 'show',
    },

    //APIGATEWAY CREDENTIALS
    smpa_apigateway_core_pwd: '3453bdfgh5HFDS6',
    smpa_apigateway_core_user: 'smpaEsuApiGw',

    //SECURITY
    smsecurity_core_pwd: 'osp123',
    smsecurity_core_user: 'seguridad',

    //LOGGER
    loggingLevel: 'warnings',              //debug, info, warnings, errors, none: si se pone none no se imprimen ningun mensaje de error
    loggingLevelFilter: 'none',

    nameZone: 'COT',

    //Version
    version: '1.2.0',
};

/*
 * For easier debugging in development mode, you can import the following file
 * to ignore zone related error stack frames such as `zone.run`, `zoneDelegate.invokeTask`.
 *
 * This import should be commented out in production mode because it will have a negative impact
 * on performance if an error is thrown.
 */
// import 'zone.js/plugins/zone-error';  // Included with Angular CLI.
