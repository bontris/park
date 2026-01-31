package com.ospinternational.sm.smpa.service.repository.seguridad;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegPermisoRol;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad PermisoRol
 * @author OSP International
 *
 */
public interface SmpasegPermisoRolRepository extends SmCrudRepository<SmpasegPermisoRol, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	public int countByRolIdAndPermisoId(Long rolId, Long permisoId);
	
	public List<SmpasegPermisoRol> findByRolId(Long rolId);
	
	public SmpasegPermisoRol findByRolIdAndPermisoId(Long rolId, Long permisoId);
	
//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByRolId(Long id);

	public int countByPermisoId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpasegPermisoRol> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpasegPermisoRol> findAll();
	
	public boolean existsByRolId(Long id);
	public boolean existsByPermisoId(Long id);
}
