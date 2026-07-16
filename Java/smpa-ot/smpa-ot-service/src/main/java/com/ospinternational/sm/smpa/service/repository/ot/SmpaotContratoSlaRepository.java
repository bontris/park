package com.ospinternational.sm.smpa.service.repository.ot;

import java.util.List;
import com.ospinternational.sm.service.common.SmCrudRepository;
import com.ospinternational.sm.smpa.service.domain.ot.SmpaotContratoSla;

/**
 * Repositorio de Acceso a Datos para la entidad ContratoSla
 */
public interface SmpaotContratoSlaRepository extends SmCrudRepository<SmpaotContratoSla, Long>{

	/** Lista todos los SLAs (no eliminados) de un contrato, ordenados por actividad */
	public List<SmpaotContratoSla> findByContratoIdOrderByActividadAsc(Long contratoId);

	/** Busca el SLA de una actividad especifica para un contrato */
	public SmpaotContratoSla findByContratoIdAndActividad(Long contratoId, String actividad);

}
