package com.ospinternational.sm.smpa.service.repository.parametros;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.parametros.SmpaparFestivos;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDate;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Festivos
 * @author OSP International
 *
 */
public interface SmpaparFestivosRepository extends SmCrudRepository<SmpaparFestivos, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public SmpaparFestivos findByFecha(LocalDate fecha);
	
	public List<SmpaparFestivos> findByFechaBetweenOrderByFechaAsc(LocalDate inicio, LocalDate fin);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaparFestivos> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaparFestivos> findAll();
	


	public SmpaparFestivos findByCodigo(String codigo);
	
}
