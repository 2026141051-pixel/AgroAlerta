package Pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import Modelo.Alerta;
import Modelo.Medicion;
import Servicios.AlertaServicio;

class AlertaServicioTest {
    private AlertaServicio servicio;

    @BeforeEach void preparar() {
        servicio = new AlertaServicio();
    }

    @Test void temperaturaDesde35GeneraRiesgoAlto() {
        Alerta a = servicio.evaluar(new Medicion(1, 7, 35.0, 50.0, "Prueba"));
        assertEquals("Alto", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("Temperatura elevada"));
        assertEquals(7, a.getCodigoZona());
    }

    @Test void temperaturaHasta5GeneraRiesgoAlto() {
        Alerta a = servicio.evaluar(new Medicion(2, 8, 5.0, 50.0, "Prueba"));
        assertEquals("Alto", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("Temperatura muy baja"));
    }

    @Test void humedadMenorA30GeneraRiesgoMedio() {
        Alerta a = servicio.evaluar(new Medicion(3, 9, 20.0, 29.9, "Prueba"));
        assertEquals("Medio", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("Humedad baja"));
    }

    @Test void humedadMayorA85GeneraRiesgoMedio() {
        Alerta a = servicio.evaluar(new Medicion(4, 10, 20.0, 85.1, "Prueba"));
        assertEquals("Medio", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("Humedad ambiental alta"));
    }

    @Test void condicionesNormalesGeneranRiesgoNormal() {
        Alerta a = servicio.evaluar(new Medicion(5, 11, 20.0, 60.0, "Prueba"));
        assertEquals("Normal", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("dentro de los rangos"));
    }

    @Test void temperaturaTienePrioridadSobreHumedad() {
        Alerta a = servicio.evaluar(new Medicion(6, 12, 37.0, 20.0, "Prueba"));
        assertEquals("Alto", a.getNivelRiesgo());
        assertTrue(a.getMensaje().contains("Temperatura elevada"));
    }
}
