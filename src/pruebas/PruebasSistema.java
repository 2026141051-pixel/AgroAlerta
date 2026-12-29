package pruebas;

import datos.GestorMediciones;
import java.io.File;
import modelo.Clasificador;
import modelo.Medicion;

/**
 * Pruebas sencillas en consola. Usan una base aparte (prueba.odb)
 * para no tocar los datos reales.
 */
public class PruebasSistema {

    private static final String BASE = "prueba.odb";
    private static int fallos = 0;

    public static void main(String[] args) {
        new File(BASE).delete();
        Clasificador.restablecer();

        probarClasificacion();
        probarCrud();

        new File(BASE).delete();
        System.out.println("\nPruebas con error: " + fallos);
        if (fallos > 0) {
            System.exit(1);
        }
    }

    private static void probarClasificacion() {
        verificar("0 grados es riesgo alto",
                Clasificador.clasificarRiesgo(0).equals(Clasificador.ALTO));
        verificar("3 grados es riesgo moderado",
                Clasificador.clasificarRiesgo(3).equals(Clasificador.MODERADO));
        verificar("4 grados no genera alerta",
                Clasificador.clasificarRiesgo(4).equals(Clasificador.SIN_ALERTA));
        verificar("No acepta un límite alto mayor al moderado",
                !Clasificador.cambiarLimiteAlto(10));
    }

    private static void probarCrud() {
        GestorMediciones gestor = new GestorMediciones(BASE);
        verificar("La base empieza vacía", gestor.getMediciones().isEmpty());

        Medicion primera = gestor.registrar("Puno", -2, 60);
        gestor.registrar("Cusco", 8, 55);
        verificar("CREAR: hay 2 mediciones", gestor.getMediciones().size() == 2);

        // Un gestor nuevo obliga a leer otra vez desde el archivo
        GestorMediciones otro = new GestorMediciones(BASE);
        verificar("LISTAR: los datos se conservan", otro.getMediciones().size() == 2);
        verificar("BUSCAR: encuentra la zona sin importar mayúsculas",
                otro.buscarPorZona("puno").size() == 1);

        verificar("ACTUALIZAR: devuelve verdadero",
                otro.actualizar(primera.getId(), "Juliaca", 2, 70));
        otro = new GestorMediciones(BASE);
        verificar("ACTUALIZAR: el cambio quedó guardado",
                otro.buscarPorId(primera.getId()).getZona().equals("Juliaca"));
        verificar("ACTUALIZAR: no duplica el registro", otro.getMediciones().size() == 2);

        verificar("ELIMINAR: devuelve verdadero", otro.eliminar(primera.getId()));
        otro = new GestorMediciones(BASE);
        verificar("ELIMINAR: queda 1 medición", otro.getMediciones().size() == 1);
        verificar("Un ID inexistente no se elimina", !otro.eliminar(999));
    }

    private static void verificar(String nombre, boolean condicion) {
        System.out.println((condicion ? "[OK]    " : "[ERROR] ") + nombre);
        if (!condicion) {
            fallos++;
        }
    }
}
