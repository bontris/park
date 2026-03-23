package com.ospinternational.sm.smpa.service.repository.reportes;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataMensaje;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Mensaje
 * @author OSP International
 *
 */
public interface SmpadataMensajeRepository extends SmCrudRepository<SmpadataMensaje, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public List<SmpadataMensaje> findTop5ByFechaEnvioBetweenAndProcesadoOrderByFechaEnvioAsc(LocalDateTime fechaEnvioInicio, LocalDateTime fechaEnvioFin, boolean procesado);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByTemaId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpadataMensaje> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpadataMensaje> findAll();
	
	public boolean existsByTemaId(Long id);
}
