package prueba;

import implementaciones.LinkedList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 
 * @Adilene Sillas 269274
 * 
 */

public class PruebaLinkedList {

    @Test
    public void testIntegerList() {
        LinkedList<Integer> lista = new LinkedList<>();

        assertTrue(lista.isEmpty());

        lista.agregarAlInicio(10);
        lista.agregarAlInicio(20);
        assertEquals(2, lista.size());

        assertEquals(1, lista.indexOf(10));
        assertEquals(-1, lista.indexOf(99));

        lista.remove(0);
        assertEquals(1, lista.size());

        lista.set(0, 50);
        assertEquals(50, lista.get(0));
    }

    @Test
    public void testStringList() {
        LinkedList<String> lista = new LinkedList<>();

        assertTrue(lista.isEmpty());

        lista.agregarAlInicio("Hola");
        lista.agregarAlInicio("Mundo");
        assertEquals(2, lista.size());

        assertEquals(1, lista.indexOf("Hola"));
        assertEquals(-1, lista.indexOf("Adios"));

        lista.remove(0);
        assertEquals(1, lista.size());

        lista.set(0, "Java");
        assertEquals("Java", lista.get(0));
    }

    @Test
    public void testClear() {
        LinkedList<Integer> lista = new LinkedList<>();
        lista.agregarAlInicio(1);
        lista.agregarAlInicio(2);
        lista.clear();
        assertTrue(lista.isEmpty());
    }

    @Test
    public void testExcepciones() {
        LinkedList<Integer> lista = new LinkedList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> lista.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.remove(0));
    }
}
