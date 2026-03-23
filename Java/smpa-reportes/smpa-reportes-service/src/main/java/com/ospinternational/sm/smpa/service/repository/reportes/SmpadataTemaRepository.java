package com.ospinternational.sm.smpa.service.repository.reportes;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataTema;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Tema
 * @author OSP International
 *
 */
public interface SmpadataTemaRepository extends SmCrudRepository<SmpadataTema, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

	public List<SmpadataTema> findByHabilitadoPerfilAdministrador(boolean habilitado);
	
	public List<SmpadataTema> findByHabilitadoPerfilSupervisor(boolean habilitado);
	
	public List<SmpadataTema> findByHabilitadoPerfilEntidad(boolean habilitado);
	
	public List<SmpadataTema> findByHabilitadoPerfilTaller(boolean habilitado);
//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpadataTema> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpadataTema> findAll();
	


	public SmpadataTema findByCodigo(String codigo);
	
}
