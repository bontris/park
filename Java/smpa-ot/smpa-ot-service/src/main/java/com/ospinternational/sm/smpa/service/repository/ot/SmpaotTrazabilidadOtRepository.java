package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotTrazabilidadOt;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad TrazabilidadOt
 * @author OSP International
 *
 */
public interface SmpaotTrazabilidadOtRepository extends SmCrudRepository<SmpaotTrazabilidadOt, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public List<SmpaotTrazabilidadOt> findByOtIdOrderByFecha(Long otId);
	public List<SmpaotTrazabilidadOt> findByOtIdOrderByFechaDesc(Long otId);
	public List<SmpaotTrazabilidadOt> findByOtIdAndFechaFinNullOrderByFecha(Long otId);
	
	public List<SmpaotTrazabilidadOt> findByFechaFinNullAndFechaLimiteBefore(LocalDateTime fechaLimite);
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaotTrazabilidadOt> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaotTrazabilidadOt> findAll();
	
}
