package Modelo;

public class ZonaAgricola {

    private int codigo;
    private String nombre;
    private String ubicacion;
    private String cultivo;

    public ZonaAgricola(int codigo, String nombre, String ubicacion, String cultivo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.cultivo = cultivo;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public String getCultivo() { return cultivo; }

    @Override
    public String toString() {
        return "Codigo: " + codigo + "\nZona: " + nombre
                + "\nUbicacion: " + ubicacion + "\nCultivo: " + cultivo;
    }
}
