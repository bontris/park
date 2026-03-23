package com.ospinternational.sm.smpa.service.repository.repuestos;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepTipoRepuesto;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad TipoRepuesto
 * @author OSP International
 *
 */
public interface SmparepTipoRepuestoRepository extends SmCrudRepository<SmparepTipoRepuesto, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmparepTipoRepuesto> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmparepTipoRepuesto> findAll();
	


	public SmparepTipoRepuesto findByCodigo(String codigo);
	

	public List<SmparepTipoRepuesto> findAllByOrderByNombreAsc();
	
}
