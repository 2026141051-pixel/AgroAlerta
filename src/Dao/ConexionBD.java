package Dao;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;

public class ConexionBD {

    private static final String ARCHIVO = "agroalerta.db";

    public static ODB abrir() {
        return ODBFactory.open(ARCHIVO);
    }

    public static void cerrar(ODB odb) {
        if (odb != null) {
            odb.close();
        }
    }
}
