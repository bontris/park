package com.ospinternational.sm.smpa.service.repository.reportes;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataSuscripcionTema;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad SuscripcionTema
 * @author OSP International
 *
 */
public interface SmpadataSuscripcionTemaRepository extends SmCrudRepository<SmpadataSuscripcionTema, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public boolean existsByTemaIdAndUsuarioId(Long metaId, Long usuarioId);
	
	@Transactional
	@Modifying	
	public void deleteByTemaIdAndUsuarioId(Long metaId, Long usuarioId);
	
	public List<SmpadataSuscripcionTema> findByTemaId(Long temaId);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByTemaId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpadataSuscripcionTema> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpadataSuscripcionTema> findAll();
	
	public boolean existsByTemaId(Long id);
}
