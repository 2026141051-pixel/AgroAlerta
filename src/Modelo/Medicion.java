package Modelo;

public class Medicion {

    private int codigo;
    private int codigoZona;
    private double temperatura;
    private double humedad;
    private String fecha;

    public Medicion(int codigo, int codigoZona, double temperatura,
            double humedad, String fecha) {
        this.codigo = codigo;
        this.codigoZona = codigoZona;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fecha = fecha;
    }

    public int getCodigo() { return codigo; }
    public int getCodigoZona() { return codigoZona; }
    public double getTemperatura() { return temperatura; }
    public double getHumedad() { return humedad; }
    public String getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Codigo: " + codigo + "\nZona: " + codigoZona
                + "\nTemperatura: " + temperatura + " C"
                + "\nHumedad: " + humedad + "%\nFecha: " + fecha;
    }
}
