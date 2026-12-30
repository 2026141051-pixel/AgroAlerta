package Dao;

import org.neodatis.odb.ODB;
import org.neodatis.odb.Objects;

import Modelo.ZonaAgricola;

public class ZonaDAO {

    public boolean registrar(ZonaAgricola zona) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<ZonaAgricola> zonas = odb.getObjects(ZonaAgricola.class);
            while (zonas.hasNext()) {
                if (zonas.next().getCodigo() == zona.getCodigo()) {
                    return false;
                }
            }
            odb.store(zona);
            return true;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public void listar() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<ZonaAgricola> zonas = odb.getObjects(ZonaAgricola.class);
            if (!zonas.hasNext()) {
                System.out.println("No hay zonas registradas.");
                return;
            }
            while (zonas.hasNext()) {
                System.out.println(zonas.next());
                System.out.println("----------------------");
            }
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public ZonaAgricola buscar(int codigo) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<ZonaAgricola> zonas = odb.getObjects(ZonaAgricola.class);
            while (zonas.hasNext()) {
                ZonaAgricola zona = zonas.next();
                if (zona.getCodigo() == codigo) {
                    return zona;
                }
            }
            return null;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }
}
