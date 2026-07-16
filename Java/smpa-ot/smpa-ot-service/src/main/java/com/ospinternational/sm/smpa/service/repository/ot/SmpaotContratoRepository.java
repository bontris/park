package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContrato;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################


//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Contrato
 * @author OSP International
 *
 */
public interface SmpaotContratoRepository extends SmCrudRepository<SmpaotContrato, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***

	public List<SmpaotContrato> findByActivoTrueOrderByCodigoAsc();

	@Query(value = "SELECT c.* FROM smpaot_contrato c " +
			"INNER JOIN smpaot_contrato_organizacion co ON co.n_contrato_id = c.n_id " +
			"WHERE c.b_activo = true AND c.b_deleted = false " +
			"AND co.n_organizacion_id = :organizacionId " +
			"AND (co.b_deleted = false OR co.b_deleted IS NULL) " +
			"ORDER BY c.s_codigo ASC", nativeQuery = true)
	public List<SmpaotContrato> findByOrganizacionId(@Param("organizacionId") Long organizacionId);

//*** SM-APPBUILDER:USER-CONTENT:END ***
	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaotContrato> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaotContrato> findAll();
	


	public SmpaotContrato findByCodigo(String codigo);
	

	public List<SmpaotContrato> findAllByOrderByCodigoAsc();
	
}
