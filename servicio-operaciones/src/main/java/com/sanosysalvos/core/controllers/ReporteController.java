package com.sanosysalvos.core.controllers;

import com.sanosysalvos.core.models.Reporte;
import com.sanosysalvos.core.services.ReporteService;
import java.util.Date;
import java.util.List;

public class ReporteController {

    private final ReporteService reporteService = new ReporteService();

    /**
     * Endpoint Simulado: POST /api/reportes/crear
     * Invocado por el BFF cuando un usuario reporta un extravío o avistamiento
     */
    public String postCrearReporte(Long mascotaId, String tipoReporte, double latitud, double longitud, String direccion) {
        // Uso estricto del Builder Pattern solicitado por la rúbrica
        Reporte nuevoReporte = Reporte.builder()
                .mascotaId(mascotaId)
                .tipoReporte(tipoReporte.toUpperCase())
                .fechaEvento(new Date())
                .estadoReporte("ACTIVO")
                .latitud(latitud)
                .longitud(longitud)
                .direccionAproximada(direccion)
                .build();

        return reporteService.publicarReporteMascota(nuevoReporte);
    }

    /**
     * Endpoint Simulado: GET /api/reportes/mapa
     * Retorna todos los puntos geográficos al BFF para renderizar el mapa global de incidencias
     */
    public List<Reporte> getMapaGlobal() {
        return reporteService.obtenerTodosLosReportes();
    }

    /**
     * Endpoint Simulado: GET /api/reportes/cercanos?lat={lat}&lng={lng}&radio={radio}
     * Utilizado para alertas de proximidad a usuarios cercanos
     */
    public List<Reporte> getReportesPorProximidad(double lat, double lng, double radioKm) {
        return reporteService.obtenerReportesCercanos(lat, lng, radioKm);
    }
}