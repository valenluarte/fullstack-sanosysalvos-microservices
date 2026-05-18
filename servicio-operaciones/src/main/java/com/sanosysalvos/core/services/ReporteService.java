package com.sanosysalvos.core.services;

import com.sanosysalvos.core.models.Reporte;
import com.sanosysalvos.core.repositories.ReporteRepository;
import com.sanosysalvos.core.repositories.OracleReporteRepositoryImpl;
import java.util.List;

public class ReporteService {

    // Instanciamos la implementación de persistencia geoespacial
    private final ReporteRepository reporteRepository = new OracleReporteRepositoryImpl();

    public String publicarReporteMascota(Reporte reporte) {
        // Validación de negocio crítica para el Geo Service: Coordenadas válidas en el mapa
        if (reporte.getLatitud() == 0.0 || reporte.getLongitud() == 0.0) {
            return "ERROR: Las coordenadas de geolocalización son obligatorias para el mapa.";
        }
        
        reporteRepository.crearReporte(reporte);
        return "SUCCESS: Alerta de mascota publicada en el mapa de incidencias.";
    }

    public List<Reporte> obtenerTodosLosReportes() {
        return reporteRepository.buscarTodos();
    }

    public List<Reporte> obtenerReportesCercanos(double latitud, double longitud, double radioKm) {
        return reporteRepository.buscarPorCercaniaGeo(latitud, longitud, radioKm);
    }
}