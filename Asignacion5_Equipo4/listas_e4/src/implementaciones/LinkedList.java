package implementaciones;

import java.util.NoSuchElementException;

/**
 * 
 * @Equipo 4
 * 
 */

public class LinkedList<T> {

    private Nodo<T> cabeza;
    private int size;

    public LinkedList() {
        this.cabeza = null;
        this.size = 0;
    }

   // Metodo que agrega un elemento al inicio de la lista 
    public void agregarAlInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        size++;
    }

    // Metodo que devuelve el tamaño de la lista.
    public int size() {
        return size;
    }

    // Metodo que obtiene el elemento en el indice indicado.
    public T get(int index) {
        validarIndice(index);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < index; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    // Metodo que reemplaza el elemento en la posicion indicada con un nuevo valor.
    public void set(int index, T elemento) {
        validarIndice(index);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < index; i++) {
            actual = actual.siguiente;
        }
        actual.dato = elemento;
    }

    // Metodo que elimina el elemento en el indice especificado de la lista.
    public void remove(int index) {
        validarIndice(index);
        if (index == 0) {
            cabeza = cabeza.siguiente;
        } else {
            Nodo<T> actual = cabeza;
            for (int i = 0; i < index - 1; i++) {
                actual = actual.siguiente;
            }
            actual.siguiente = actual.siguiente.siguiente;
        }
        size--;
    }

    // Metodo que devuelve el indice de la primera ocurrencia del elemento indicado.
    // Si no existe, regresa -1
    public int indexOf(T elemento) {
        Nodo<T> actual = cabeza;
        int index = 0;
        while (actual != null) {
            if (actual.dato.equals(elemento)) {
                return index;
            }
            actual = actual.siguiente;
            index++;
        }
        return -1;
    }

    // Metodo que elimina todos los elementos de la lista, dejandola vacia.
    public void clear() {
        cabeza = null;
        size = 0;
    }

    // Metodo que verifica si la lista esta vacia.
    public boolean isEmpty() {
        return size == 0;
    }

    // Metodo privado que valida que el indice proporcionado sea valido.
    // Si no lo es, lanza una excepcion IndexOutOfBoundsException.
    private void validarIndice(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("El Índice esta fuera de rango: " + index);
        }
    }
}