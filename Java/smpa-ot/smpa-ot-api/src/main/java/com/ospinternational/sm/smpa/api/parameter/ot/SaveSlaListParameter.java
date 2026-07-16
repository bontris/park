package com.ospinternational.sm.smpa.api.parameter.ot;

import java.util.List;
import com.ospinternational.sm.api.parameter.SmBaseParameter;
import com.ospinternational.sm.smpa.api.data.ot.SmpaotContratoSlaApi;

/**
 * Parametro para guardar la lista de SLAs de un contrato.
 * Hace upsert por (contratoId, actividad).
 */
public class SaveSlaListParameter extends SmBaseParameter {

	/** Id del contrato al que pertenecen los SLAs */
	private Long contratoId;

	/** Lista de SLAs (una por actividad) */
	private List<SmpaotContratoSlaApi> slaList;

	public Long getContratoId() {
		return contratoId;
	}

	public void setContratoId(Long contratoId) {
		this.contratoId = contratoId;
	}

	public List<SmpaotContratoSlaApi> getSlaList() {
		return slaList;
	}

	public void setSlaList(List<SmpaotContratoSlaApi> slaList) {
		this.slaList = slaList;
	}
}
