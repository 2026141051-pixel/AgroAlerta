package Pruebas;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import Estructuras.ListaEnlazada;

class ListaEnlazadaTest {
    @Test void listaNuevaEstaVacia() {
        ListaEnlazada<String> lista = new ListaEnlazada<>();
        assertTrue(lista.estaVacia());
        assertEquals(0, lista.getTamanio());
    }

    @Test void agregarTresElementosActualizaTamanio() {
        ListaEnlazada<String> lista = new ListaEnlazada<>();
        lista.agregar("Temperatura");
        lista.agregar("Humedad");
        lista.agregar("Alerta");
        assertFalse(lista.estaVacia());
        assertEquals(3, lista.getTamanio());
    }

    @Test void mostrarImprimeLosElementosEnOrden() {
        ListaEnlazada<String> lista = new ListaEnlazada<>();
        lista.agregar("Primero");
        lista.agregar("Segundo");
        PrintStream original = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(salida));
            lista.mostrar();
        } finally {
            System.setOut(original);
        }
        String texto = salida.toString();
        assertTrue(texto.indexOf("Primero") >= 0);
        assertTrue(texto.indexOf("Segundo") > texto.indexOf("Primero"));
    }
}
