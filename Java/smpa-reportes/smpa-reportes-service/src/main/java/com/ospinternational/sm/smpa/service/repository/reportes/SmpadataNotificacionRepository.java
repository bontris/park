package com.ospinternational.sm.smpa.service.repository.reportes;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.reportes.SmpadataNotificacion;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import com.ospinternational.sm.smpa.service.domain.enums.reportes.SmpadataTipoNotificacion;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad Notificacion
 * @author OSP International
 *
 */
public interface SmpadataNotificacionRepository extends SmCrudRepository<SmpadataNotificacion, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public List<SmpadataNotificacion> findTop5ByUsuarioIdAndEntregadoFalseAndTipoNotificacionOrderByFechaAsc(Long usuarioId, SmpadataTipoNotificacion tipo);
	
	@Transactional
	@Modifying
	@Query("update SmpadataNotificacion set entregado = ?2, fechaEntregado=?3 where id = ?1")
	public void updateEntregado(Long id, Boolean entregado, LocalDateTime fechaEntregado);
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByMensajeId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpadataNotificacion> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpadataNotificacion> findAll();
	
	public boolean existsByMensajeId(Long id);
}
