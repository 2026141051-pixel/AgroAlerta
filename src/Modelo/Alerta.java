package Modelo;

public class Alerta {

    private int codigo;
    private int codigoZona;
    private String nivelRiesgo;
    private String mensaje;
    private String fecha;

    public Alerta(int codigo, int codigoZona, String nivelRiesgo,
            String mensaje, String fecha) {
        this.codigo = codigo;
        this.codigoZona = codigoZona;
        this.nivelRiesgo = nivelRiesgo;
        this.mensaje = mensaje;
        this.fecha = fecha;
    }

    public int getCodigo() { return codigo; }
    public int getCodigoZona() { return codigoZona; }
    public String getNivelRiesgo() { return nivelRiesgo; }
    public String getMensaje() { return mensaje; }
    public String getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Codigo: " + codigo + "\nZona: " + codigoZona
                + "\nNivel de riesgo: " + nivelRiesgo
                + "\nMensaje: " + mensaje + "\nFecha: " + fecha;
    }
}
