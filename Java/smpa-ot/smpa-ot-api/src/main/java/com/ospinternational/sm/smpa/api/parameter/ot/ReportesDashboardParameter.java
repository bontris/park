package com.ospinternational.sm.smpa.api.parameter.ot;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import com.ospinternational.sm.api.parameter.SmBaseParameter;

/**
 * Filtros del dashboard de reportes. Todos opcionales: null o vacío = no filtrar.
 * El rango de fechas aplica sobre la fecha de creación de la OT.
 */
public class ReportesDashboardParameter extends SmBaseParameter implements Serializable {

    private static final long serialVersionUID = 1L;

    private Date fechaDesde;
    private Date fechaHasta;
    private Long contratoId;
    private Long entidadId;
    private Long tallerId;
    private List<String> estados;
    private String claseVehiculo;

    public Date getFechaDesde() { return fechaDesde; }
    public void setFechaDesde(Date v) { this.fechaDesde = v; }
    public Date getFechaHasta() { return fechaHasta; }
    public void setFechaHasta(Date v) { this.fechaHasta = v; }
    public Long getContratoId() { return contratoId; }
    public void setContratoId(Long v) { this.contratoId = v; }
    public Long getEntidadId() { return entidadId; }
    public void setEntidadId(Long v) { this.entidadId = v; }
    public Long getTallerId() { return tallerId; }
    public void setTallerId(Long v) { this.tallerId = v; }
    public List<String> getEstados() { return estados; }
    public void setEstados(List<String> v) { this.estados = v; }
    public String getClaseVehiculo() { return claseVehiculo; }
    public void setClaseVehiculo(String v) { this.claseVehiculo = v; }

    @Override
    public String toString() {
        return "ReportesDashboardParameter [fechaDesde=" + fechaDesde + ", fechaHasta=" + fechaHasta + ", contratoId=" + contratoId
                + ", entidadId=" + entidadId + ", tallerId=" + tallerId + ", estados=" + estados + ", claseVehiculo=" + claseVehiculo + "]" + super.toString();
    }
}
