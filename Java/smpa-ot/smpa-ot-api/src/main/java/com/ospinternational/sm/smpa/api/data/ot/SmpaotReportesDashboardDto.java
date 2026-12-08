package com.ospinternational.sm.smpa.api.data.ot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Agregados del dashboard de reportes. Cada lista usa {@link Fila} con etiquetas y métricas
 * cuyo significado depende de la lista (documentado en cada campo).
 */
public class SmpaotReportesDashboardDto implements Serializable {

    private static final long serialVersionUID = 1L;

    public Long totalOts = 0L;
    public Double totalCotizado = 0d;
    public Double totalFacturado = 0d;
    public Long totalVehiculos = 0L;

    public Double presupuestoAsignado = 0d;
    public Double presupuestoReservado = 0d;
    public Double presupuestoEjecutado = 0d;

    /** label=contrato, label2=estado, count=OTs, valor=total cotizado */
    public List<Fila> porContratoEstado = new ArrayList<>();
    /** label=contrato, count=OTs, valor=total cotizado, valor2=facturado */
    public List<Fila> porContrato = new ArrayList<>();
    /** label=estado, count=OTs, valor=total cotizado */
    public List<Fila> porEstado = new ArrayList<>();
    /** label=clase vehículo, count=OTs, valor=total cotizado */
    public List<Fila> porClaseVehiculo = new ArrayList<>();
    /** label=mes (yyyy-MM), count=OTs, valor=total cotizado, valor2=facturado */
    public List<Fila> porMes = new ArrayList<>();
    /** label=entidad, count=OTs, valor=total cotizado, valor2=ejecutado (FACTURADA+CERRADA) */
    public List<Fila> porEntidad = new ArrayList<>();
    /** label=entidad, label2=contrato, valor=asignado, valor2=reservado, valor3=ejecutado (cerrado) */
    public List<Fila> presupuestoPorEntidad = new ArrayList<>();
    /** label=estado, label2=clase vehículo, label3=contrato, label4=entidad, count=OTs, valor=total cotizado */
    public List<Fila> detalle = new ArrayList<>();

    public static class Fila implements Serializable {
        private static final long serialVersionUID = 1L;
        public String label;
        public String label2;
        public String label3;
        public String label4;
        public Long count;
        public Double valor;
        public Double valor2;
        public Double valor3;

        public Fila() {}

        public Fila(String label, String label2, String label3, String label4, Long count, Double valor, Double valor2, Double valor3) {
            this.label = label; this.label2 = label2; this.label3 = label3; this.label4 = label4;
            this.count = count; this.valor = valor; this.valor2 = valor2; this.valor3 = valor3;
        }
    }
}
