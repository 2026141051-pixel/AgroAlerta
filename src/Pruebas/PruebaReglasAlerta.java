package Pruebas;

import Modelo.Medicion;
import Modelo.Alerta;
import Servicios.AlertaServicio;

public class PruebaReglasAlerta {

    public static void main(String[] args) {
        AlertaServicio servicio = new AlertaServicio();

        Medicion medicion = new Medicion(9001, 1, 37.0, 45.0, "Prueba");
        Alerta alerta = servicio.evaluar(medicion);

        if ("Alto".equals(alerta.getNivelRiesgo())) {
            System.out.println("PRUEBA CORRECTA: temperatura alta identificada.");
        } else {
            System.out.println("PRUEBA FALLIDA: se esperaba nivel Alto.");
        }

        System.out.println(alerta);
    }
}
