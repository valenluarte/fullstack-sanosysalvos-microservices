package com.sanosysalvos.core.repositories;

    import com.sanosysalvos.core.models.Reporte;
    import java.util.List;

    public interface ReporteRepository {
        void crearReporte(Reporte reporte);
        List<Reporte> buscarTodos();
        List<Reporte> buscarPorCercaniaGeo(double latitud, double longitud, double radioKm);
    }