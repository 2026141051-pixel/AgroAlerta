package Pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Modelo.Alerta;
import Modelo.Medicion;
import Modelo.ZonaAgricola;

class ModeloTest {
    @Test void medicionConservaSusDatos() {
        Medicion m = new Medicion(10, 2, 27.5, 60.0, "30/12/2026 10:00");
        assertEquals(10, m.getCodigo());
        assertEquals(2, m.getCodigoZona());
        assertEquals(27.5, m.getTemperatura(), 0.0001);
        assertEquals(60.0, m.getHumedad(), 0.0001);
        assertEquals("30/12/2026 10:00", m.getFecha());
        assertTrue(m.toString().contains("Temperatura: 27.5 C"));
    }

    @Test void zonaAgricolaConservaSusDatos() {
        ZonaAgricola z = new ZonaAgricola(1, "Sector A", "Huancavelica", "Papa");
        assertEquals(1, z.getCodigo());
        assertEquals("Sector A", z.getNombre());
        assertEquals("Huancavelica", z.getUbicacion());
        assertEquals("Papa", z.getCultivo());
        assertTrue(z.toString().contains("Cultivo: Papa"));
    }

    @Test void alertaConservaSusDatos() {
        Alerta a = new Alerta(5, 1, "Alto", "Temperatura elevada", "30/12/2026");
        assertEquals(5, a.getCodigo());
        assertEquals(1, a.getCodigoZona());
        assertEquals("Alto", a.getNivelRiesgo());
        assertEquals("Temperatura elevada", a.getMensaje());
        assertEquals("30/12/2026", a.getFecha());
        assertTrue(a.toString().contains("Nivel de riesgo: Alto"));
    }
}
