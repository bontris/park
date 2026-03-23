package com.ospinternational.sm.smpa.service.repository.seguridad;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.seguridad.SmpasegUsuario;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Usuario
 * @author OSP International
 *
 */
public interface SmpasegUsuarioRepository extends SmCrudRepository<SmpasegUsuario, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByRolId(Long id);

	public int countByOrganizacionId(Long id);

	public int countByDominioId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpasegUsuario> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpasegUsuario> findAll();
	
	public boolean existsByRolId(Long id);
	public boolean existsByOrganizacionId(Long id);
	public boolean existsByDominioId(Long id);


	public SmpasegUsuario findByEmail(String email);
	
}
