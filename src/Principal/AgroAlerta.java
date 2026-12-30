package Principal;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import Dao.AlertaDAO;
import Dao.MedicionDAO;
import Dao.ZonaDAO;
import Modelo.Medicion;
import Modelo.ZonaAgricola;
import Servicios.AlertaServicio;
import Estructuras.ListaEnlazada;

public class AgroAlerta {

    private static Scanner sc = new Scanner(System.in);
    private static ZonaDAO zonaDAO = new ZonaDAO();
    private static MedicionDAO medicionDAO = new MedicionDAO();
    private static AlertaDAO alertaDAO = new AlertaDAO();
    private static AlertaServicio alertaServicio = new AlertaServicio();

    public static void main(String[] args) {
        int opcion = 0;

        do {
            System.out.println("\nSISTEMA AGROALERTA");
            System.out.println("1. Registrar zona agricola");
            System.out.println("2. Listar zonas agricolas");
            System.out.println("3. Registrar medicion");
            System.out.println("4. Listar mediciones");
            System.out.println("5. Generar alerta desde una medicion");
            System.out.println("6. Listar alertas");
            System.out.println("7. Mostrar ejemplo de lista enlazada");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1: registrarZona(); break;
                    case 2: zonaDAO.listar(); break;
                    case 3: registrarMedicion(); break;
                    case 4: medicionDAO.listar(); break;
                    case 5: generarAlerta(); break;
                    case 6: alertaDAO.listar(); break;
                    case 7: ejemploLista(); break;
                    case 8: System.out.println("Gracias por utilizar AgroAlerta."); break;
                    default: System.out.println("Opcion no valida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            } catch (Exception e) {
                System.out.println("No se pudo completar la operacion: " + e.getMessage());
            }
        } while (opcion != 8);
    }

    private static void registrarZona() {
        System.out.print("Codigo de zona: ");
        int codigo = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre de la zona: ");
        String nombre = sc.nextLine();
        System.out.print("Ubicacion: ");
        String ubicacion = sc.nextLine();
        System.out.print("Cultivo: ");
        String cultivo = sc.nextLine();

        ZonaAgricola zona = new ZonaAgricola(codigo, nombre, ubicacion, cultivo);
        if (zonaDAO.registrar(zona)) {
            System.out.println("Zona registrada correctamente.");
        } else {
            System.out.println("Ya existe una zona con ese codigo.");
        }
    }

    private static void registrarMedicion() {
        System.out.print("Codigo de medicion: ");
        int codigo = Integer.parseInt(sc.nextLine());
        System.out.print("Codigo de zona: ");
        int codigoZona = Integer.parseInt(sc.nextLine());

        if (zonaDAO.buscar(codigoZona) == null) {
            System.out.println("La zona no existe. Registrela primero.");
            return;
        }

        System.out.print("Temperatura en grados C: ");
        double temperatura = Double.parseDouble(sc.nextLine());
        System.out.print("Humedad en porcentaje: ");
        double humedad = Double.parseDouble(sc.nextLine());

        if (humedad < 0 || humedad > 100) {
            System.out.println("La humedad debe estar entre 0 y 100.");
            return;
        }

        String fecha = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Medicion medicion = new Medicion(codigo, codigoZona,
                temperatura, humedad, fecha);

        if (medicionDAO.registrar(medicion)) {
            System.out.println("Medicion registrada correctamente.");
        } else {
            System.out.println("Ya existe una medicion con ese codigo.");
        }
    }

    private static void generarAlerta() {
        System.out.print("Codigo de medicion: ");
        int codigo = Integer.parseInt(sc.nextLine());
        Medicion medicion = medicionDAO.buscar(codigo);

        if (medicion == null) {
            System.out.println("No se encontro la medicion.");
            return;
        }

        if (alertaServicio.registrarAlertaDeMedicion(medicion)) {
            System.out.println("Alerta generada y guardada.");
        } else {
            System.out.println("No se pudo guardar la alerta. Verifique que el codigo no este repetido.");
        }
    }

    private static void ejemploLista() {
        ListaEnlazada<String> lista = new ListaEnlazada<String>();
        lista.agregar("Temperatura registrada");
        lista.agregar("Humedad registrada");
        lista.agregar("Alerta revisada");
        System.out.println("Elementos almacenados en la lista enlazada:");
        lista.mostrar();
        System.out.println("Cantidad de elementos: " + lista.getTamanio());
    }
}
