package datos;

import java.util.ArrayList;
import modelo.Medicion;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.Objects;
import org.neodatis.odb.core.query.IQuery;
import org.neodatis.odb.core.query.criteria.Where;
import org.neodatis.odb.impl.core.query.criteria.CriteriaQuery;

/**
 * Acceso a la base de datos Neodatis (DAO = Data Access Object).
 * Cada método abre la base, hace su trabajo y la cierra en "finally".
 */
public class MedicionDAO {

    private final String archivo;

    /** @param archivo nombre del archivo de la base de datos */
    public MedicionDAO(String archivo) {
        this.archivo = archivo;
    }

    /** CREATE: guarda una medición nueva. */
    public void guardar(Medicion medicion) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(archivo);
            odb.store(medicion);
        } finally {
            cerrar(odb);
        }
    }

    /** READ: devuelve todas las mediciones guardadas. */
    public ArrayList<Medicion> listar() {
        ODB odb = null;
        try {
            odb = ODBFactory.open(archivo);
            ArrayList<Medicion> lista = new ArrayList<>();
            Objects<?> resultado = odb.getObjects(Medicion.class);
            for (Object objeto : resultado) {
                lista.add((Medicion) objeto);
            }
            return lista;
        } finally {
            cerrar(odb);
        }
    }

    /** READ: busca una medición por su id. Devuelve null si no existe. */
    public Medicion buscarPorId(int id) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(archivo);
            return buscar(odb, id);
        } finally {
            cerrar(odb);
        }
    }

    /** UPDATE: cambia los datos de una medición. Devuelve false si no existe. */
    public boolean actualizar(int id, String zona, double temperatura, double humedad) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(archivo);
            Medicion medicion = buscar(odb, id);
            if (medicion == null) {
                return false;
            }
            medicion.setZona(zona);
            medicion.setTemperatura(temperatura);
            medicion.setHumedad(humedad);
            odb.store(medicion); // al ser un objeto ya leído, Neodatis lo actualiza
            return true;
        } finally {
            cerrar(odb);
        }
    }

    /** DELETE: elimina una medición. Devuelve false si no existe. */
    public boolean eliminar(int id) {
        ODB odb = null;
        try {
            odb = ODBFactory.open(archivo);
            Medicion medicion = buscar(odb, id);
            if (medicion == null) {
                return false;
            }
            odb.delete(medicion);
            return true;
        } finally {
            cerrar(odb);
        }
    }

    // Consulta por id usando una base que ya está abierta.
    private Medicion buscar(ODB odb, int id) {
        IQuery consulta = new CriteriaQuery(Medicion.class, Where.equal("id", id));
        Objects<?> resultado = odb.getObjects(consulta);
        for (Object objeto : resultado) {
            return (Medicion) objeto;
        }
        return null;
    }

    // Cierre seguro: al cerrar, Neodatis confirma (guarda) los cambios.
    private void cerrar(ODB odb) {
        if (odb != null) {
            odb.close();
        }
    }
}
