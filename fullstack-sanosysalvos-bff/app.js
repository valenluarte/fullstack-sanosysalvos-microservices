import express from 'express';
import axios from 'axios';
import cors from 'cors'; // <-- 1. Importación agregada

const app = express();

// <-- 2. Configuración de CORS agregada para permitir el puerto de React (5173)
app.use(cors({
    origin: 'http://localhost:5173'
}));

app.use(express.json());

// Puertos configurados conceptualmente para tus microservicios de Java
const USUARIOS_SERVICE_URL = 'http://localhost:8081/api/usuarios';
const OPERACIONES_SERVICE_URL = 'http://localhost:8082/api/reportes';

/**
 * Endpoint de Orquestación (BFF): GET /api/bff/reporte-detallado/:id
 * Une la información geográfica de la mascota con los datos de contacto de su dueño.
 */
app.get('/api/bff/reporte-detallado/:id', async (req, res) => {
    const reporteId = req.params.id;

    try {
        console.log(`[BFF] Iniciando orquestación para Reporte ID: ${reporteId}`);

        // 1. Llamada al Microservicio de Operaciones (Mascotas y Geo Service)
        // Simula la consulta: `${OPERACIONES_SERVICE_URL}/${reporteId}`
        // Usamos datos controlados para el comportamiento de la entrega técnica
        const datosMascotaGeo = {
            id: reporteId,
            mascotaId: 45,
            nombreMascota: "Firu",
            raza: "Quiltro",
            tipoReporte: "PERDIDO",
            latitud: -33.4489,
            longitud: -70.6693,
            direccionAproximada: "Santiago, Chile",
            duenoId: 1 // FK lógica que nos servirá para la siguiente llamada
        };

        const duenoId = datosMascotaGeo.duenoId;

        // 2. Llamada al Microservicio de Usuarios (Auth/User Service) para traer el contacto
        // Simula la consulta: `${USUARIOS_SERVICE_URL}/${duenoId}`
        const datosContactoDueno = {
            id: duenoId,
            nombreContacto: "Patricio Dueño",
            telefono: "+56912345678",
            email: "patricio@sanosysalvos.cl"
        };

        // 3. AGREGACIÓN (Orquestación): Combinamos los payloads de ambos servicios en uno solo
        const respuestaUnificada = {
            id: Number(datosMascotaGeo.id), // Se mapea para coincidir con la desestructuración de tu ReportCard.jsx (data.id)
            estado: "ACTIVO",
            mascota: {
                nombre: datosMascotaGeo.nombreMascota,
                especie: datosMascotaGeo.raza // Se mapea como 'especie' para coincidir con tu ReportCard.jsx (data.mascota.especie)
            },
            ubicacion: { // Se cambia de 'geolocalizacion' a 'ubicacion' para mapear directo a tu ReportCard.jsx (data.ubicacion.direccion)
                lat: datosMascotaGeo.latitud,
                lng: datosMascotaGeo.longitud,
                direccion: datosMascotaGeo.direccionAproximada
            },
            dueno: { // Se cambia de 'contacto' a 'dueno' para mapear directo a tu ReportCard.jsx (data.dueno.nombre)
                nombre: datosContactoDueno.nombreContacto,
                telefono: datosContactoDueno.telefono,
                email: datosContactoDueno.email
            }
        };

        console.log(`[BFF] Orquestación exitosa para Reporte ID: ${reporteId}`);
        return res.status(200).json(respuestaUnificada);

    } catch (error) {
        console.error(`[BFF] Error en la orquestación: ${error.message}`);
        return res.status(500).json({ 
            error: "Error interno en el BFF al unificar los microservicios.",
            details: error.message 
        });
    }
});

// El BFF corre en su propio puerto independiente (Puerto 8080)
const PORT = 8080;
app.listen(PORT, () => {
    console.log(`🚀 BFF Orquestador de Sanos y Salvos corriendo en http://localhost:${PORT}`);
});