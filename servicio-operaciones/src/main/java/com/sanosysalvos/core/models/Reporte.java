package com.sanosysalvos.core.models;

    import lombok.AllArgsConstructor;
    import lombok.Builder;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    import java.util.Date;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public class Reporte {
        private Long id;
        private Long mascotaId;
        private String tipoReporte;   // "PERDIDO" o "ENCONTRADO"
        private Date fechaEvento;
        private String estadoReporte; // "ACTIVO" o "RESUELTO"
        
        // Atributos de Geolocalización (Geo Service)
        private double latitud;
        private double longitud;
        private String direccionAproximada;
    }