package Servicios;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Dao.AlertaDAO;
import Modelo.Alerta;
import Modelo.Medicion;

public class AlertaServicio {

    private AlertaDAO alertaDAO = new AlertaDAO();

    // Umbrales demostrativos; deben ajustarse al cultivo y a la zona real.
    public Alerta evaluar(Medicion medicion) {
        String nivel = "Normal";
        String mensaje = "Las condiciones registradas estan dentro de los rangos configurados.";

        if (medicion.getTemperatura() >= 35) {
            nivel = "Alto";
            mensaje = "Temperatura elevada. Se recomienda revisar el cultivo y la disponibilidad de agua.";
        } else if (medicion.getTemperatura() <= 5) {
            nivel = "Alto";
            mensaje = "Temperatura muy baja. Se recomienda proteger el cultivo.";
        } else if (medicion.getHumedad() < 30) {
            nivel = "Medio";
            mensaje = "Humedad baja. Se recomienda verificar la humedad del suelo.";
        } else if (medicion.getHumedad() > 85) {
            nivel = "Medio";
            mensaje = "Humedad ambiental alta. Se recomienda vigilar posibles enfermedades del cultivo.";
        }

        String fecha = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        return new Alerta((int) (System.currentTimeMillis() % 100000000),
                medicion.getCodigoZona(), nivel, mensaje, fecha);
    }

    public boolean registrarAlertaDeMedicion(Medicion medicion) {
        Alerta alerta = evaluar(medicion);
        return alertaDAO.registrar(alerta);
    }
}
