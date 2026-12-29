package modelo;

/**
 * Reglas para saber si una temperatura representa riesgo de helada.
 */
public class Clasificador {

    public static final String ALTO = "RIESGO ALTO";
    public static final String MODERADO = "RIESGO MODERADO";
    public static final String SIN_ALERTA = "SIN ALERTA";

    private static double limiteAlto = 0;
    private static double limiteModerado = 3;

    /**
     * Clasifica una temperatura según los límites configurados.
     *
     * @param temperatura temperatura en grados Celsius
     * @return el nivel de riesgo
     */
    public static String clasificarRiesgo(double temperatura) {
        if (temperatura <= limiteAlto) {
            return ALTO;
        } else if (temperatura <= limiteModerado) {
            return MODERADO;
        }
        return SIN_ALERTA;
    }

    /**
     * Devuelve la recomendación que corresponde a una temperatura.
     *
     * @param temperatura temperatura en grados Celsius
     * @return texto con la recomendación
     */
    public static String obtenerRecomendacion(double temperatura) {
        switch (clasificarRiesgo(temperatura)) {
            case ALTO:
                return "Aplicar medidas de protección inmediatamente.";
            case MODERADO:
                return "Mantener vigilancia y proteger los cultivos.";
            default:
                return "Continuar con el monitoreo preventivo.";
        }
    }

    /** Cambia el límite alto. Devuelve false si supera al moderado. */
    public static boolean cambiarLimiteAlto(double nuevo) {
        if (nuevo > limiteModerado) {
            return false;
        }
        limiteAlto = nuevo;
        return true;
    }

    /** Cambia el límite moderado. Devuelve false si es menor al alto. */
    public static boolean cambiarLimiteModerado(double nuevo) {
        if (nuevo < limiteAlto) {
            return false;
        }
        limiteModerado = nuevo;
        return true;
    }

    /** Vuelve a los límites originales (0 y 3 grados). */
    public static void restablecer() {
        limiteAlto = 0;
        limiteModerado = 3;
    }
}
