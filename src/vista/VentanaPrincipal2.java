package vista;

import datos.GestorMediciones;
import java.util.ArrayList;
import java.util.Scanner;
import modelo.Clasificador;
import modelo.Medicion;

/**
 * Menú principal en consola del sistema de alerta de heladas AgroAlerta.
 */
public class VentanaPrincipal2 {

    static Scanner sc = new Scanner(System.in);
    static GestorMediciones gestor;

    static String nombreSistema = "AgroAlerta";
    static String responsable = "Administrador";
    static boolean notificacionesActivas = true;

    /** Punto de inicio del programa. */
    public static void main(String[] args) {

        gestor = new GestorMediciones("agroalerta.odb");
        int opcion;

        do {
            System.out.println("\n==================================");
            System.out.println("          " + nombreSistema);
            System.out.println("     SISTEMA DE ALERTA DE HELADAS");
            System.out.println("==================================");
            System.out.println("1. Inicio");
            System.out.println("2. Monitoreo climático");
            System.out.println("3. Alertas de heladas");
            System.out.println("4. Estadísticas");
            System.out.println("5. Historial");
            System.out.println("6. Configuración");
            System.out.println("0. Salir");
            System.out.println("==================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    inicio();
                    break;
                case 2:
                    monitoreo();
                    break;
                case 3:
                    alertas();
                    break;
                case 4:
                    estadisticas();
                    break;
                case 5:
                    historial();
                    break;
                case 6:
                    configuracion();
                    break;
                case 0:
                    System.out.println("\nGracias por utilizar " + nombreSistema);
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    // 1. INICIO
    static void inicio() {
        System.out.println("\n========== INICIO ==========");
        System.out.println("Sistema: " + nombreSistema);
        System.out.println("Responsable: " + responsable);
        System.out.println("Total de mediciones: " + gestor.getMediciones().size());
        System.out.println("Notificaciones: "
                + (notificacionesActivas ? "Activadas" : "Desactivadas"));
        System.out.println("============================");
    }

    // 2. MONITOREO
    static void monitoreo() {

        System.out.println("\n====== MONITOREO CLIMÁTICO ======");

        String zona = leerTexto("Ingrese la zona o provincia: ");
        double temperatura = leerDouble("Ingrese la temperatura (°C): ");
        double humedad = leerHumedad("Ingrese la humedad (%): ");

        Medicion nueva = gestor.registrar(zona, temperatura, humedad);

        System.out.println("\nMedición registrada correctamente.");
        mostrarMedicion(nueva);

        if (notificacionesActivas
                && !Clasificador.clasificarRiesgo(temperatura).equals(Clasificador.SIN_ALERTA)) {
            System.out.println("\n¡NOTIFICACIÓN! Se detectó una situación de riesgo.");
        }
    }

    /** Muestra en pantalla los datos de una medición. */
    static void mostrarMedicion(Medicion m) {

        System.out.println("----------------------------------");
        System.out.println("ID: " + m.getId());
        System.out.println("Zona: " + m.getZona());
        System.out.println("Temperatura: " + m.getTemperatura() + " °C");
        System.out.println("Humedad: " + m.getHumedad() + " %");
        System.out.println("Fecha: " + m.getFecha());
        System.out.println("Riesgo: " + Clasificador.clasificarRiesgo(m.getTemperatura()));
        System.out.println("Recomendación: "
                + Clasificador.obtenerRecomendacion(m.getTemperatura()));
        System.out.println("----------------------------------");
    }

    // 3. ALERTAS
    static void alertas() {

        System.out.println("\n========== ALERTAS DE HELADAS ==========");

        int total = 0;

        for (Medicion m : gestor.getMediciones()) {
            if (!Clasificador.clasificarRiesgo(m.getTemperatura())
                    .equals(Clasificador.SIN_ALERTA)) {
                mostrarMedicion(m);
                total++;
            }
        }

        if (total == 0) {
            System.out.println("No existen alertas registradas.");
        } else {
            System.out.println("Total de alertas: " + total);
        }
    }

    // 4. ESTADÍSTICAS
    static void estadisticas() {

        System.out.println("\n========== ESTADÍSTICAS ==========");

        ArrayList<Medicion> mediciones = gestor.getMediciones();

        if (mediciones.isEmpty()) {
            System.out.println("No hay mediciones registradas.");
            return;
        }

        int alto = 0;
        int moderado = 0;
        int sinAlerta = 0;
        double suma = 0;

        for (Medicion m : mediciones) {

            suma += m.getTemperatura();

            String riesgo = Clasificador.clasificarRiesgo(m.getTemperatura());

            if (riesgo.equals(Clasificador.ALTO)) {
                alto++;
            } else if (riesgo.equals(Clasificador.MODERADO)) {
                moderado++;
            } else {
                sinAlerta++;
            }
        }

        double promedio = suma / mediciones.size();

        System.out.println("Total de mediciones: " + mediciones.size());
        System.out.println("Riesgo alto: " + alto);
        System.out.println("Riesgo moderado: " + moderado);
        System.out.println("Sin alerta: " + sinAlerta);
        System.out.printf("Temperatura promedio: %.2f °C%n", promedio);
    }

    // 5. HISTORIAL (listar, buscar, actualizar y eliminar)
    static void historial() {

        System.out.println("\n========== HISTORIAL ==========");

        if (gestor.getMediciones().isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        for (Medicion m : gestor.getMediciones()) {
            mostrarMedicion(m);
        }

        System.out.println("\n1. Buscar por zona");
        System.out.println("2. Actualizar un registro");
        System.out.println("3. Eliminar un registro");
        System.out.println("0. Volver");

        int opcion = leerEntero("Seleccione: ");

        switch (opcion) {
            case 1:
                buscarPorZona();
                break;
            case 2:
                actualizarRegistro();
                break;
            case 3:
                eliminarRegistro();
                break;
            case 0:
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    static void buscarPorZona() {
        String zona = leerTexto("Zona a buscar: ");
        ArrayList<Medicion> encontradas = gestor.buscarPorZona(zona);

        if (encontradas.isEmpty()) {
            System.out.println("No hay registros de esa zona.");
        }
        for (Medicion m : encontradas) {
            mostrarMedicion(m);
        }
    }

    static void actualizarRegistro() {
        int id = leerEntero("Ingrese el ID del registro: ");

        if (gestor.buscarPorId(id) == null) {
            System.out.println("No existe un registro con ese ID.");
            return;
        }

        String zona = leerTexto("Nueva zona: ");
        double temperatura = leerDouble("Nueva temperatura (°C): ");
        double humedad = leerHumedad("Nueva humedad (%): ");

        gestor.actualizar(id, zona, temperatura, humedad);
        System.out.println("Registro actualizado correctamente.");
    }

    static void eliminarRegistro() {
        int id = leerEntero("Ingrese el ID del registro: ");

        if (gestor.eliminar(id)) {
            System.out.println("Registro eliminado correctamente.");
        } else {
            System.out.println("No existe un registro con ese ID.");
        }
    }

    // 6. CONFIGURACIÓN
    static void configuracion() {

        int opcion;

        do {
            System.out.println("\n========== CONFIGURACIÓN ==========");
            System.out.println("1. Cambiar nombre del sistema");
            System.out.println("2. Cambiar responsable");
            System.out.println("3. Cambiar límite de riesgo alto");
            System.out.println("4. Cambiar límite de riesgo moderado");
            System.out.println("5. Activar/desactivar notificaciones");
            System.out.println("6. Restablecer configuración");
            System.out.println("0. Volver");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    nombreSistema = leerTexto("Nuevo nombre: ");
                    System.out.println("Nombre actualizado.");
                    break;

                case 2:
                    responsable = leerTexto("Nuevo responsable: ");
                    System.out.println("Responsable actualizado.");
                    break;

                case 3:
                    double nuevoAlto = leerDouble("Nuevo límite alto (°C): ");

                    if (Clasificador.cambiarLimiteAlto(nuevoAlto)) {
                        System.out.println("Límite actualizado.");
                    } else {
                        System.out.println("El límite alto no puede superar al moderado.");
                    }
                    break;

                case 4:
                    double nuevoModerado =
                            leerDouble("Nuevo límite moderado (°C): ");

                    if (Clasificador.cambiarLimiteModerado(nuevoModerado)) {
                        System.out.println("Límite actualizado.");
                    } else {
                        System.out.println("El límite moderado no puede ser menor al alto.");
                    }
                    break;

                case 5:
                    notificacionesActivas = !notificacionesActivas;
                    System.out.println("Notificaciones "
                            + (notificacionesActivas ? "activadas." : "desactivadas."));
                    break;

                case 6:
                    nombreSistema = "AgroAlerta";
                    responsable = "Administrador";
                    Clasificador.restablecer();
                    notificacionesActivas = true;
                    System.out.println("Configuración restablecida.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    // VALIDAR NÚMEROS ENTEROS
    static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    // VALIDAR NÚMEROS DECIMALES
    static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double numero = Double.parseDouble(sc.nextLine().replace(',', '.'));
                // parseDouble también acepta "NaN" e "Infinity": se rechazan
                if (Double.isFinite(numero)) {
                    return numero;
                }
                System.out.println("Ingrese un número válido.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    // La humedad se vuelve a pedir hasta que esté entre 0 y 100
    static double leerHumedad(String mensaje) {
        double humedad = leerDouble(mensaje);
        while (humedad < 0 || humedad > 100) {
            System.out.println("La humedad debe estar entre 0 y 100.");
            humedad = leerDouble(mensaje);
        }
        return humedad;
    }

    // LEER TEXTO
    static String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Este campo no puede estar vacío.");
            }
        } while (texto.isEmpty());

        return texto;
    }
}
