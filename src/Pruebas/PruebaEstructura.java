package Pruebas;

import Estructuras.ListaEnlazada;

public class PruebaEstructura {

    public static void main(String[] args) {
        ListaEnlazada<String> lista = new ListaEnlazada<String>();

        lista.agregar("Primera alerta");
        lista.agregar("Segunda alerta");
        lista.agregar("Tercera alerta");

        if (lista.getTamanio() == 3 && !lista.estaVacia()) {
            System.out.println("PRUEBA CORRECTA: la lista enlazada almacena 3 elementos.");
        } else {
            System.out.println("PRUEBA FALLIDA.");
        }

        lista.mostrar();
    }
}
