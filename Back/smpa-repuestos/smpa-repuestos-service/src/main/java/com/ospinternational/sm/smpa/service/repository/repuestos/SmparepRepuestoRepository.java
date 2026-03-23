package com.ospinternational.sm.smpa.service.repository.repuestos;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuesto;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Repuesto
 * @author OSP International
 *
 */
public interface SmparepRepuestoRepository extends SmCrudRepository<SmparepRepuesto, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countBySistemaId(Long id);

	public int countBySubsistemaId(Long id);

	public int countByTipoId(Long id);

	public int countByCategoriaTallerId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmparepRepuesto> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmparepRepuesto> findAll();
	
	public boolean existsBySistemaId(Long id);
	public boolean existsBySubsistemaId(Long id);
	public boolean existsByTipoId(Long id);
	public boolean existsByCategoriaTallerId(Long id);


	public SmparepRepuesto findByCodigo(String codigo);
	
}
