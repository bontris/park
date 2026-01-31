package com.ospinternational.sm.smpa.service.repository.repuestos;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.repuestos.SmparepRepuestosPorTipoVehiculo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad RepuestosPorTipoVehiculo
 * @author OSP International
 *
 */
public interface SmparepRepuestosPorTipoVehiculoRepository extends SmCrudRepository<SmparepRepuestosPorTipoVehiculo, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByTipoVehiculoId(Long id);

	public int countByRepuestoId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmparepRepuestosPorTipoVehiculo> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmparepRepuestosPorTipoVehiculo> findAll();
	
	public boolean existsByTipoVehiculoId(Long id);
	public boolean existsByRepuestoId(Long id);
}
