package com.ospinternational.sm.smpa.service.repository.seguridad;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegOrganizacion;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Organizacion
 * @author OSP International
 *
 */
public interface SmpasegOrganizacionRepository extends SmCrudRepository<SmpasegOrganizacion, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByCategoriaTallerId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpasegOrganizacion> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpasegOrganizacion> findAll();
	
	public boolean existsByCategoriaTallerId(Long id);


	public SmpasegOrganizacion findByCodigo(String codigo);
	

	public List<SmpasegOrganizacion> findAllByOrderByNombreAsc();
	
}
