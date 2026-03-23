package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import org.springframework.data.domain.Pageable;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotOrdenTrabajo;
//*** SM-APPBUILDER:USER-CONTENT:START:HEAD ***********************************
//*** SM-APPBUILDER:OPTIONS:ENABLE ############################################

import java.time.LocalDateTime;
import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado;
import com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes;
//import com.ospinternational.sm.smpa.service.domain.pojo.ot.PresupuestoCerrado;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.ospinternational.sm.api.data.AgregatedData;
import com.ospinternational.sm.api.data.AgregatedTimeData;

//*** SM-APPBUILDER:USER-CONTENT:END ******************************************
/**
 * Repositorio de Acceso a Datos para la entidad OrdenTrabajo
 * @author OSP International
 *
 */
public interface SmpaotOrdenTrabajoRepository extends SmCrudRepository<SmpaotOrdenTrabajo, Long>{
//*** SM-APPBUILDER:USER-CONTENT:START:BODY:1: ***
	
	public List<SmpaotOrdenTrabajo> findByPlacaAndCierreIsNull(String placa);
	
	public int countByPlacaAndCierreIsNull(String placa);
	
	public List<SmpaotOrdenTrabajo> findByEntidadIdAndCreacionIsBetween(Long entidadId, LocalDateTime inicio, LocalDateTime fin);
	
	public List<SmpaotOrdenTrabajo> findByTallerIdAndCreacionIsBetween(Long entidadId, LocalDateTime inicio, LocalDateTime fin);

	public List<SmpaotOrdenTrabajo> findByEntidadIdAndTallerIdAndCreacionIsBetween(Long entidadId, Long tallerId, LocalDateTime inicio, LocalDateTime fin);	
		
	@Transactional
	@Modifying
	@Query("update SmpaotOrdenTrabajo set alarma = ?2 where id = ?1")
	public void updateAlarma(Long id, Boolean alarma);
	
	public List<SmpaotOrdenTrabajo> findByCierreNullAndFechaAnsEstadoBefore(LocalDateTime fecha);
	
	public List<SmpaotOrdenTrabajo> findByCierreNullAndFechaAnsCancelacionBefore(LocalDateTime fecha);
	
	//*******************************************************/
	//Metodos para tablero de control
	//*******************************************************/
	
	/** Ordenes de Trabajo Abiertad*/
	public int countByCierreIsNull();
	
	public int countByCierreIsNullAndEntidadId(Long entidadId);
	
	public int countByCierreIsNullAndTallerId(Long tallerId);
	
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+
			"ot.estado, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot WHERE estado NOT IN ('CERRADA', 'CANCELADA')" + 
			" GROUP BY e_estado"
			)
	public List<DatosPorEstado> ordenesPorEstado();
	
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes("+
			"	date_trunc('month', creacion) as periodo ," + 
			"	count(*)," + 
			"	COALESCE(SUM((CASE WHEN cierre IS NOT NULL THEN 1 END)), 0) as cerradoscount," + 
			"	SUM(totalCerrado)" + 
			"	) FROM SmpaotOrdenTrabajo" + 
			"	WHERE creacion BETWEEN ?1 AND ?2" + 
			"	GROUP BY periodo"
			)
	public List<DatosPorMes> cerradosPorMes(LocalDateTime inicio, LocalDateTime fin);	
	
	
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData("+
			"t.codigo as taller, e.codigo as entidad, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot INNER JOIN SmpaotEntidad e ON ot.entidadId = e.id INNER JOIN SmpaotTaller t ON ot.tallerId = t.id "+
			" WHERE ot.cierre IS NULL" + 
			" GROUP BY t.codigo, e.codigo"
			)	
	public List<AgregatedData> abiertosporTalleryEntidad();
	
	/**total en alarmas */
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+ 
			"case when alarma='true' then 'SI' else 'NO' end as alarma, COUNT(*))" + 
			"FROM SmpaotOrdenTrabajo WHERE alarma = 'true'" + 
			"GROUP BY alarma"
			)
	public List<DatosPorEstado> totalenAlarmas();
	
	/**ordenesPorEstadoPorEntidad */
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+
			"ot.estado, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot WHERE estado NOT IN ('CERRADA', 'CANCELADA')" + 
			" AND ot.entidadId = ?1"+
			" GROUP BY e_estado"
			)
	public List<DatosPorEstado> ordenesPorEstadoPorEntidad(Long entidadId);
	
	/**total en alarmas por entidad */
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+ 
			"case when alarma='true' then 'SI' else 'NO' end as alarma, COUNT(*))" + 
			"FROM SmpaotOrdenTrabajo WHERE alarma = 'true' AND entidadId = ?1 " + 
			"GROUP BY alarma"
			)
	public List<DatosPorEstado> totalenAlarmasxEntidad(Long entidadId);
	
	/**abiertosporTalleryEntidad por entidad */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData("+
			"t.codigo as taller, e.codigo as entidad, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot INNER JOIN SmpaotEntidad e ON ot.entidadId = e.id INNER JOIN SmpaotTaller t ON ot.tallerId = t.id "+
			" WHERE ot.cierre IS NULL AND ot.entidadId=?1" + 
			" GROUP BY t.codigo, e.codigo"
			)	
	public List<AgregatedData> abiertosporTalleryEntidadxId(Long entidadId);
	
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes("+
			"	date_trunc('month', creacion) as periodo ," + 
			"	count(*)," + 
			"	COALESCE(SUM((CASE WHEN cierre IS NOT NULL THEN 1 END)), 0) as cerradoscount," + 
			"	SUM(totalCerrado)" + 
			"	) FROM SmpaotOrdenTrabajo" + 
			"	WHERE creacion BETWEEN ?1 AND ?2 AND entidadId=?3" + 
			"	GROUP BY periodo"
			)
	public List<DatosPorMes> cerradosPorMesxEntidad(LocalDateTime inicio, LocalDateTime fin,Long entidadId);
	
	
	/**ordenesPorEstadoPortaller */
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+
			"ot.estado, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot WHERE estado NOT IN ('CERRADA', 'CANCELADA')" + 
			" AND ot.tallerId = ?1"+
			" GROUP BY e_estado"
			)
	public List<DatosPorEstado> ordenesPorEstadoPorTaller(Long tallerId);
	
	/**total en alarmas por entidad */
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorEstado("+ 
			"case when alarma='true' then 'SI' else 'NO' end as alarma, COUNT(*))" + 
			"FROM SmpaotOrdenTrabajo WHERE alarma = 'true' AND tallerId = ?1 " + 
			"GROUP BY alarma"
			)
	public List<DatosPorEstado> totalenAlarmasxTaller(Long tallerId);
	
	/**abiertosporTalleryEntidad por taller */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData("+
			"t.codigo as taller, e.codigo as entidad, COUNT(*))"+
			" FROM SmpaotOrdenTrabajo ot INNER JOIN SmpaotEntidad e ON ot.entidadId = e.id INNER JOIN SmpaotTaller t ON ot.tallerId = t.id "+
			" WHERE ot.cierre IS NULL AND ot.tallerId=?1" + 
			" GROUP BY t.codigo, e.codigo"
			)	
	public List<AgregatedData> abiertosporTallerxId(Long tallerId);
	
	@Query("SELECT NEW com.ospinternational.sm.smpa.service.domain.pojo.ot.DatosPorMes("+
			"	date_trunc('month', creacion) as periodo ," + 
			"	count(*)," + 
			"	COALESCE(SUM((CASE WHEN cierre IS NOT NULL THEN 1 END)), 0) as cerradoscount," + 
			"	SUM(totalCerrado)" + 
			"	) FROM SmpaotOrdenTrabajo" + 
			"	WHERE creacion BETWEEN ?1 AND ?2 AND tallerId=?3" + 
			"	GROUP BY periodo"
			)
	public List<DatosPorMes> cerradosPorMesxTaller(LocalDateTime inicio, LocalDateTime fin,Long tallerId);
	

	/*@Query(""
	/**presupuesto */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"e.codigo, t.codigo,"+ 
			"case when pr.valorCerrado is null then 0 else pr.valorCerrado end as valorCerrado" + 
			")" + 
			"FROM SmpaotPresupuesto pr left outer JOIN SmpaotEntidad e ON e.id = pr.entidad left outer JOIN SmpaotTaller t ON t.id = pr.taller"
			)
	public List<AgregatedData> presupuestoTalleryEntidad();
	
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"e.codigo, t.codigo,"+ 
			"case when pr.valorCerrado is null then 0 else pr.valorCerrado end as valorCerrado" + 
			")" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotEntidad e ON e.id = pr.entidad INNER JOIN SmpaotTaller t ON t.id = pr.taller"
			)
	public List<AgregatedData> presupuestoGeneral();
	

	/** presupuesto cerrado general */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(pr.id," + 
			"case when t.codigo is null then e.codigo else case when e.codigo is null then t.codigo else '' end end as label1," + 
			"case when pr.valorCerrado is null then 0 else pr.valorCerrado end as valorCerrado, " + 
			"case when pr.valorPresupuesto is null then 0 else pr.valorPresupuesto end as valorPresupuesto," + 
			"case when pr.valorReservado is null then 0 else pr.valorReservado end as valorReservado)" + 
			"FROM SmpaotPresupuesto pr LEFT OUTER JOIN SmpaotTaller t ON t.id = pr.tallerId LEFT OUTER JOIN SmpaotEntidad e ON e.id = pr.entidadId\r\n" + 
			"WHERE pr.estado = 'CERRADO'  "
			)	
	public List<AgregatedData> presupuestoCerradoGeneral();


	/** presupuesto por taller */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData( 'VALOR_CERRADO', 'VALOR_PRESUPUESTO','VALOR_RESERVADO', t.codigo ," + 
			"sum(pr.valorCerrado) as valorcerrado, " + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(0.0) as totalcotizado) " + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotTaller t ON t.id = pr.tallerId " + 
			"WHERE pr.estado like 'ACTIVO' and pr.tallerId=?1 AND pr.categoria = 'TALLER_ENTIDAD' " + 
			"group by t.id,  t.codigo"
			)	
	public List<AgregatedData> presupuestoxTaller(Long tallerId);
	
	/** presupuesto por ENTIDAD */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData( 'VALOR_CERRADO', 'VALOR_PRESUPUESTO','VALOR_RESERVADO', t.codigo ," + 
			"sum(pr.valorCerrado) as valorcerrado, " + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(0.0) as totalcotizado) " + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotEntidad t ON t.id = pr.entidadId " + 
			"WHERE pr.estado like 'ACTIVO' and pr.entidadId=?1 AND pr.categoria = 'ENTIDAD'" + 
			"group by t.id,  t.codigo"
			)	
	public List<AgregatedData> presupuestoxEntidad(Long entidadId);
	
	
	/**valores suma presupuesto por entidad*/
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"t.codigo as entidad," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotEntidad t ON t.id = pr.entidadId " + 
			"WHERE pr.estado like 'ACTIVO' AND pr.categoria = 'ENTIDAD' " + 
			"group by t.codigo"
			)	
	public List<AgregatedData> presupuestoEntidades();
	
	
	/** presupuesto por taller */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"t.codigo as taller," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotTaller t ON t.id = pr.tallerId " + 
			"WHERE pr.estado like 'ACTIVO' AND pr.categoria = 'TALLER_ENTIDAD' " + 
			"group by t.codigo"
			)	
	public List<AgregatedData> presupuestoTalleres();
	
	/** presupuesto por contrato */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"t.codigo as taller," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotContrato t ON t.id = pr.contratoId " + 
			"WHERE pr.estado like 'ACTIVO' AND pr.categoria = 'ENTIDAD' " + 
			"group by t.codigo"
			)	
	public List<AgregatedData> presupuestoContratos();
	
	/** presupuesto por entidadId */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"CASE WHEN t.codigo IS NULL THEN 'N/A' ELSE t.codigo end ," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotEntidad e ON e.id = pr.entidadId LEFT OUTER JOIN SmpaotTaller t ON t.id = pr.tallerId  " + 
			"WHERE pr.estado like 'ACTIVO' AND pr.entidadId=?1 AND pr.categoria = 'ENTIDAD'" + 
			"group by t.codigo"
			)	
	public List<AgregatedData> presupuestoEntidadId(Long entidadId);
	
	/** presupuesto por TALLERId */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"e.codigo as entidad," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotEntidad e ON e.id = pr.entidadId INNER JOIN SmpaotTaller t ON t.id = pr.tallerId  " + 
			"WHERE pr.estado like 'ACTIVO' AND pr.tallerId=?1 AND pr.categoria = 'TALLER_ENTIDAD'" + 
			"group by e.codigo"
			)	
	public List<AgregatedData> presupuestoTallerId(Long tallerId);
	
	
	/** presupuesto por contrato Id */
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
			"t.codigo as contrato," + 
			"sum(pr.valorPresupuesto) as valorpresupuesto, " + 
			"sum(pr.valorReservado) as valorreservado, " + 
			"sum(pr.valorCerrado) as valorcerrado, " + 			
			"sum(0.0) as totalcotizado)" + 
			"FROM SmpaotPresupuesto pr INNER JOIN SmpaotContrato t ON t.id = pr.contratoId " + 
			"WHERE pr.estado = 'ACTIVO' AND pr.contratoId=?1 AND pr.categoria = 'ENTIDAD'" + 
			"group by t.codigo"
			)	
	public List<AgregatedData> presupuestoContratosId(Long contratoId);

	
	/** Suma valores para presupuesto*/
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
		"sum(ot.totalCotizado) as totalCotizado, " + 
		"sum(ot.totalCerrado) as totalCerrado " + 
		") FROM SmpaotOrdenTrabajo ot  " + 
		"WHERE ot.contratoId=?1 AND ot.tallerId=?2 AND ot.entidadId=?3 AND ot.estado NOT IN ('CANCELADA')"
		)	
	public List<AgregatedData> sumValoresOtPresupuestoTallerEntidad(Long contratoId, Long tallerId, Long entidadId);
	
	/** Suma valores para presupuesto*/
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
		"sum(ot.totalCotizado) as totalCotizado, " + 
		"sum(ot.totalCerrado) as totalCerrado " + 
		") FROM SmpaotOrdenTrabajo ot  " + 
		"WHERE ot.contratoId=?1 AND ot.tallerId=?2 AND ot.estado NOT IN ('CANCELADA')"
		)	
	public List<AgregatedData> sumValoresOtPresupuestoTaller(Long contratoId, Long tallerId);
	
	/** Suma valores para presupuesto*/
	@Query("SELECT NEW com.ospinternational.sm.api.data.AgregatedData(" + 
		"sum(ot.totalCotizado) as totalCotizado, " + 
		"sum(ot.totalCerrado) as totalCerrado " + 
		") FROM SmpaotOrdenTrabajo ot  " + 
		"WHERE ot.contratoId=?1 AND ot.entidadId=?2 AND ot.estado NOT IN ('CANCELADA')"
		)	
	public List<AgregatedData> sumValoresOtPresupuestoEntidad(Long contratoId, Long entidadId);	
	
	

//*** SM-APPBUILDER:USER-CONTENT:END ***
	public int countByTipoMantenimientoId(Long id);

	public int countByEntidadId(Long id);

	public int countByTallerId(Long id);

	public int countByContratoId(Long id);

	/**
	 * Equivalente a un findAll.Se utiliza para el listado en web
	 * Como el findAll no soporta paginacion se utiliza este metodo para obtener todo
	 * @param pageable Permite paginacion de los registros
	 * @return Lista de Todos los Maestros paginados
	 */
	public List<SmpaotOrdenTrabajo> findByIdNotNull(Pageable pageable);
	
	/**
	 * 
	 * @return Conteo de Todos los Maestros 
	 */
	public int  countByIdNotNull();	
	

	public List<SmpaotOrdenTrabajo> findAll();
	
	public boolean existsByTipoMantenimientoId(Long id);
	public boolean existsByEntidadId(Long id);
	public boolean existsByTallerId(Long id);
	public boolean existsByContratoId(Long id);
}
