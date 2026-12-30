package Pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Estructuras.Nodo;

class NodoTest {
    @Test void constructorGuardaDatoYNoTieneSiguiente() {
        Nodo<String> nodo = new Nodo<>("Alerta");
        assertEquals("Alerta", nodo.getDato());
        assertNull(nodo.getSiguiente());
    }

    @Test void permiteEnlazarOtroNodo() {
        Nodo<Integer> primero = new Nodo<>(1);
        Nodo<Integer> segundo = new Nodo<>(2);
        primero.setSiguiente(segundo);
        assertSame(segundo, primero.getSiguiente());
        assertEquals(2, primero.getSiguiente().getDato());
    }
}
