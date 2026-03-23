package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotPresupuesto;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotCategoriaPresupuesto;
import com.ospinternational.sm.smpa.service.domain.enums.ot.SmpaotEstadoPresupuesto;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Presupuesto
 * @author OSP International
 *
 */
public interface SmpaotPresupuestoRepository extends SmCrudRepository<SmpaotPresupuesto, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public SmpaotPresupuesto findByCategoriaAndTallerIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto categoria, Long tallerId, SmpaotEstadoPresupuesto estado, Long contratoId);
	
	public SmpaotPresupuesto findByCategoriaAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto categoria, Long entidadId, SmpaotEstadoPresupuesto estado, Long contratoId);
	
	public SmpaotPresupuesto findByCategoriaAndTallerIdAndEntidadIdAndEstadoAndContratoId(SmpaotCategoriaPresupuesto categoria, Long tallerId, Long entidadId, SmpaotEstadoPresupuesto estado, Long contratoId);
	
	public List<SmpaotPresupuesto> findByEstado(SmpaotEstadoPresupuesto estado);	
	
	public List<SmpaotPresupuesto> findByCategoriaAndEstadoAndContratoId(SmpaotCategoriaPresupuesto categoria, SmpaotEstadoPresupuesto estado, Long contratoId);
	
	public List<SmpaotPresupuesto> findByEstadoAndContratoId(SmpaotEstadoPresupuesto estado, Long contratoId);
	


//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByContratoId(Long id);

	public int countByEntidadId(Long id);

	public int countByTallerId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaotPresupuesto> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaotPresupuesto> findAll();
	
	public boolean existsByContratoId(Long id);
	public boolean existsByEntidadId(Long id);
	public boolean existsByTallerId(Long id);
}
