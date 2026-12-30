package Dao;

import org.neodatis.odb.ODB;
import org.neodatis.odb.Objects;

import Modelo.Alerta;

public class AlertaDAO {

    public boolean registrar(Alerta alerta) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Alerta> alertas = odb.getObjects(Alerta.class);
            while (alertas.hasNext()) {
                if (alertas.next().getCodigo() == alerta.getCodigo()) {
                    return false;
                }
            }
            odb.store(alerta);
            return true;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public void listar() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Alerta> alertas = odb.getObjects(Alerta.class);
            if (!alertas.hasNext()) {
                System.out.println("No hay alertas registradas.");
                return;
            }
            while (alertas.hasNext()) {
                System.out.println(alertas.next());
                System.out.println("----------------------");
            }
        } finally {
            ConexionBD.cerrar(odb);
        }
    }

    public Alerta buscar(int codigo) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Alerta> alertas = odb.getObjects(Alerta.class);
            while (alertas.hasNext()) {
                Alerta alerta = alertas.next();
                if (alerta.getCodigo() == codigo) {
                    return alerta;
                }
            }
            return null;
        } finally {
            ConexionBD.cerrar(odb);
        }
    }
}
