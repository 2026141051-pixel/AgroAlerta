package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una medición climática tomada en una zona.
 * Los objetos de esta clase se guardan directamente en Neodatis.
 */
public class Medicion {

    private int id;
    private String zona;
    private double temperatura;
    private double humedad;
    // La fecha se guarda como texto: es simple y Neodatis la almacena sin problemas.
    private String fecha;

    /**
     * Crea una medición con la fecha y hora actuales.
     *
     * @param id          número único de la medición
     * @param zona        zona o provincia
     * @param temperatura temperatura en grados Celsius
     * @param humedad     humedad en porcentaje (0 a 100)
     */
    public Medicion(int id, String zona, double temperatura, double humedad) {
        this.id = id;
        this.zona = zona;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fecha = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public int getId() {
        return id;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getHumedad() {
        return humedad;
    }

    public void setHumedad(double humedad) {
        this.humedad = humedad;
    }

    public String getFecha() {
        return fecha;
    }
}
