package Dao;

import org.neodatis.odb.ODB;
import org.neodatis.odb.Objects;

import Modelo.Medicion;

public class MedicionDAO {

    public boolean registrar(Medicion medicion) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Medicion> datos = odb.getObjects(Medicion.class);
            while (datos.hasNext()) {
                if (datos.next().getCodigo() == medicion.getCodigo()) {
                    return false;
                }
            }
            odb.store(medicion);
            return true;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public void listar() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Medicion> datos = odb.getObjects(Medicion.class);
            if (!datos.hasNext()) {
                System.out.println("No hay mediciones registradas.");
                return;
            }
            while (datos.hasNext()) {
                System.out.println(datos.next());
                System.out.println("----------------------");
            }
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public Medicion buscar(int codigo) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Medicion> datos = odb.getObjects(Medicion.class);
            while (datos.hasNext()) {
                Medicion medicion = datos.next();
                if (medicion.getCodigo() == codigo) {
                    return medicion;
                }
            }
            return null;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }
}
