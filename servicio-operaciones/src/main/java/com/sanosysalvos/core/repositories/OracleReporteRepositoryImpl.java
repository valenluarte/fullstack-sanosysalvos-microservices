package com.sanosysalvos.core.repositories;

    import com.sanosysalvos.core.config.DatabaseConnectionManager;
    import com.sanosysalvos.core.models.Reporte;
    import java.sql.Connection;
    import java.util.ArrayList;
    import java.util.List;

    public class OracleReporteRepositoryImpl implements ReporteRepository {

        @Override
        public void crearReporte(Reporte reporte) {
            System.out.println("Mascota reportada como [" + reporte.getTipoReporte() + 
                               "] en coordenadas: " + reporte.getLatitud() + ", " + reporte.getLongitud());
        }

        @Override
        public List<Reporte> buscarTodos() {
            List<Reporte> listaMock = new ArrayList<>();
            
            listaMock.add(Reporte.builder()
                    .id(7001L)
                    .mascotaId(45L)
                    .tipoReporte("PERDIDO")
                    .latitud(-33.4489)
                    .longitud(-70.6693)
                    .direccionAproximada("Santiago, Chile")
                    .estadoReporte("ACTIVO")
                    .build());
                    
            return listaMock;
        }

        @Override
        public List<Reporte> buscarPorCercaniaGeo(double latitud, double longitud, double radioKm) {
            System.out.println("Buscando reportes geo-cercanos en un radio de " + radioKm + " KM.");
            return buscarTodos();
        }
    }