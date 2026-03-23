/**
 * Modelo Entidad tipoVehiculo
 */
 import { Serie } from '../../serie/models/serie.model';
 import { Marca } from '../../marca/models/marca.model';


//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************

export interface TipoVehiculo {

	/** Id del registro */
	id: number;

//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/** Codigo Unico */
	codigo: string;

	/** Marca */
	marca: Marca;

	/** Serie */
	serie: Serie;

	/** Modelo */
	modelo: number;

	/** Clase Vehiculo */
	clase: ClaseVehiculo;

	/** Combustible */
	tipoCombustible: TipoCombustible;

	/** Cilindraje */
	cilindraje: number;

}
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:models: ***


export interface DownloadPdfTipoVehiculo extends Partial<TipoVehiculo> { }

export interface ShowDtoTipoVehiculo extends Partial<TipoVehiculo> { }

//*** SM-APPBUILDER:USER-CONTENT:END ***

/** ENUMERARION PARA CAMPO clase: Clase de Vehiculo */
export enum ClaseVehiculo {
	/** AUTOMOVIL */
	AUTOMOVIL = "CLASEVEHICULO.AUTOMOVIL"
	/** CAMIONETA */
	,CAMIONETA = "CLASEVEHICULO.CAMIONETA"
	/** CAMPERO */
	,CAMPERO = "CLASEVEHICULO.CAMPERO"
	/** MOTOCICLETA */
	,MOTOCICLETA = "CLASEVEHICULO.MOTOCICLETA"
	/** BUS */
	,BUS = "CLASEVEHICULO.BUS"
	/** MICROBUS */
	,MICROBUS = "CLASEVEHICULO.MICROBUS"
	/** CAMION */
	,CAMION = "CLASEVEHICULO.CAMION"
	/** VOLQUETA */
	,VOLQUETA = "CLASEVEHICULO.VOLQUETA"
	/** TRACTOCAMION */
	,TRACTOCAMION = "CLASEVEHICULO.TRACTOCAMION"
	/** MAQ. CONSTRUCCION O MINERA */
	,MAQ_CONSTRUCCION_MINERA = "CLASEVEHICULO.MAQ_CONSTRUCCION_MINERA"
	/** REMOLQUE */
	,REMOLQUE = "CLASEVEHICULO.REMOLQUE"
	/** SEMIREMOLQUE */
	,SEMIREMOLQUE = "CLASEVEHICULO.SEMIREMOLQUE"
	/** MOTOTRICICLO */
	,MOTOTRICICLO = "CLASEVEHICULO.MOTOTRICICLO"
	/** CUATRIMOTO */
	,CUATRIMOTO = "CLASEVEHICULO.CUATRIMOTO"
	/** CICLOMOTOR */
	,CICLOMOTOR = "CLASEVEHICULO.CICLOMOTOR"
	/** TRICIMOTO */
	,TRICIMOTO = "CLASEVEHICULO.TRICIMOTO"
	/** CUADRICICLO */
	,CUADRICICLO = "CLASEVEHICULO.CUADRICICLO"
	/** MOTOCARRO */
	,MOTOCARRO = "CLASEVEHICULO.MOTOCARRO"
	/** SIN CLASE */
	,SIN_CLASE = "CLASEVEHICULO.SIN_CLASE"
}


export enum ClaseVehiculoApi {
	/** AUTOMOVIL */
	AUTOMOVIL = "AUTOMOVIL"
	/** CAMIONETA */
	,CAMIONETA = "CAMIONETA"
	/** CAMPERO */
	,CAMPERO = "CAMPERO"
	/** MOTOCICLETA */
	,MOTOCICLETA = "MOTOCICLETA"
	/** BUS */
	,BUS = "BUS"
	/** MICROBUS */
	,MICROBUS = "MICROBUS"
	/** CAMION */
	,CAMION = "CAMION"
	/** VOLQUETA */
	,VOLQUETA = "VOLQUETA"
	/** TRACTOCAMION */
	,TRACTOCAMION = "TRACTOCAMION"
	/** MAQ. CONSTRUCCION O MINERA */
	,MAQ_CONSTRUCCION_MINERA = "MAQ_CONSTRUCCION_MINERA"
	/** REMOLQUE */
	,REMOLQUE = "REMOLQUE"
	/** SEMIREMOLQUE */
	,SEMIREMOLQUE = "SEMIREMOLQUE"
	/** MOTOTRICICLO */
	,MOTOTRICICLO = "MOTOTRICICLO"
	/** CUATRIMOTO */
	,CUATRIMOTO = "CUATRIMOTO"
	/** CICLOMOTOR */
	,CICLOMOTOR = "CICLOMOTOR"
	/** TRICIMOTO */
	,TRICIMOTO = "TRICIMOTO"
	/** CUADRICICLO */
	,CUADRICICLO = "CUADRICICLO"
	/** MOTOCARRO */
	,MOTOCARRO = "MOTOCARRO"
	/** SIN CLASE */
	,SIN_CLASE = "SIN_CLASE"
}

/** ENUMERARION PARA CAMPO tipoCombustible: Tipo Combustible */
export enum TipoCombustible {
	/** Gasolina */
	GASOLINA = "TIPOCOMBUSTIBLE.GASOLINA"
	/** Diesel */
	,DIESEL = "TIPOCOMBUSTIBLE.DIESEL"
	/** GNV */
	,GNV = "TIPOCOMBUSTIBLE.GNV"
	/** GAS GASOL */
	,GAS_GASOL = "TIPOCOMBUSTIBLE.GAS_GASOL"
	/** ELECTRICO */
	,ELECTRICO = "TIPOCOMBUSTIBLE.ELECTRICO"
	/** GASO ELEC */
	,GASO_ELEC = "TIPOCOMBUSTIBLE.GASO_ELEC"
	/** DIES ELEC */
	,DIES_ELEC = "TIPOCOMBUSTIBLE.DIES_ELEC"
	/** HIDROGENO */
	,HIDROGENO = "TIPOCOMBUSTIBLE.HIDROGENO"
	/** ETANOL */
	,ETANOL = "TIPOCOMBUSTIBLE.ETANOL"
	/** BIODIESEL */
	,BIODIESEL = "TIPOCOMBUSTIBLE.BIODIESEL"
	/** GLP */
	,GLP = "TIPOCOMBUSTIBLE.GLP"
}

//*** SM-APPBUILDER:USER-CONTENT:END ***
