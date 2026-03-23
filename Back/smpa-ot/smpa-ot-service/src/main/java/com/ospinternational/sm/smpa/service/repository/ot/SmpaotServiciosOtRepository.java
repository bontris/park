package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotServiciosOt;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad ServiciosOt
 * @author OSP International
 *
 */
public interface SmpaotServiciosOtRepository extends SmCrudRepository<SmpaotServiciosOt, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public List<SmpaotServiciosOt> findByOtIdOrderByFecha(Long otId);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaotServiciosOt> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaotServiciosOt> findAll();
	
}
