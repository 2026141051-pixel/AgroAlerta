package datos;

import java.util.ArrayList;
import modelo.Medicion;

/**
 * Une la estructura de datos (ArrayList en memoria) con la base de datos.
 * Cada cambio se hace en Neodatis y luego se vuelve a cargar la lista.
 */
public class GestorMediciones {

    private final MedicionDAO dao;
    private ArrayList<Medicion> mediciones;

    /** @param archivo nombre del archivo de la base de datos */
    public GestorMediciones(String archivo) {
        dao = new MedicionDAO(archivo);
        cargar();
    }

    // Trae los datos de la base a la lista en memoria.
    private void cargar() {
        mediciones = dao.listar();
        mediciones.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
    }

    /** Crea, guarda y devuelve una medición nueva. */
    public Medicion registrar(String zona, double temperatura, double humedad) {
        Medicion nueva = new Medicion(siguienteId(), zona, temperatura, humedad);
        dao.guardar(nueva);
        cargar();
        return nueva;
    }

    /** @return la lista de mediciones en memoria */
    public ArrayList<Medicion> getMediciones() {
        return mediciones;
    }

    /** Búsqueda lineal por id en el ArrayList. Devuelve null si no existe. */
    public Medicion buscarPorId(int id) {
        for (Medicion m : mediciones) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    /** Búsqueda lineal por zona, sin distinguir mayúsculas. */
    public ArrayList<Medicion> buscarPorZona(String zona) {
        ArrayList<Medicion> encontradas = new ArrayList<>();
        for (Medicion m : mediciones) {
            if (m.getZona().equalsIgnoreCase(zona)) {
                encontradas.add(m);
            }
        }
        return encontradas;
    }

    /** Actualiza una medición. Devuelve false si el id no existe. */
    public boolean actualizar(int id, String zona, double temperatura, double humedad) {
        boolean correcto = dao.actualizar(id, zona, temperatura, humedad);
        cargar();
        return correcto;
    }

    /** Elimina una medición. Devuelve false si el id no existe. */
    public boolean eliminar(int id) {
        boolean correcto = dao.eliminar(id);
        cargar();
        return correcto;
    }

    // El id nuevo es el mayor que existe + 1.
    private int siguienteId() {
        int mayor = 0;
        for (Medicion m : mediciones) {
            mayor = Math.max(mayor, m.getId());
        }
        return mayor + 1;
    }
}
