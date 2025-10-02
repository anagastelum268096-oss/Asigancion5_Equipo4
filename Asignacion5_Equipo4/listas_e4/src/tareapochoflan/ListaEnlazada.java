package tareapochoflan;

import implementaciones.LinkedList;

/**
 * 
 * @Equipo4
 * 
 */

public class ListaEnlazada {
    public static void main(String[] args) {
        System.out.println("Prueba con Integer");
        LinkedList<Integer> listaEnteros = new LinkedList<>();

        // Lista vacia
        System.out.println("Lista vacia: " + listaEnteros.isEmpty());

        // Agregar un entero
        listaEnteros.agregarAlInicio(10);
        listaEnteros.agregarAlInicio(20);
        System.out.println("Lista despues de agregar 20 y 10:");
        imprimirLista(listaEnteros);

        // Obtener indice de la primera ocurrencia
        int indice = listaEnteros.indexOf(10);
        System.out.println("Indice del 10: " + indice);

        // Eliminar la primera ocurrencia
        listaEnteros.remove(indice);
        System.out.println("Lista despues de eliminar el 10:");
        imprimirLista(listaEnteros);

        System.out.println("\n=== Prueba con String ===");
        LinkedList<String> listaStrings = new LinkedList<>();

        // Lista vacia
        System.out.println("Lista vacia: " + listaStrings.isEmpty());

        // Agregar una cadena
        listaStrings.agregarAlInicio("Hola");
        listaStrings.agregarAlInicio("Mundo");
        System.out.println("Lista despues de agregar 'Mundo' y 'Hola':");
        imprimirLista(listaStrings);

        // Obtener indice de la primera ocurrencia
        int indiceStr = listaStrings.indexOf("Hola");
        System.out.println("Indice de 'Hola': " + indiceStr);

        // Eliminar la primera ocurrencia
        listaStrings.remove(indiceStr);
        System.out.println("Lista despues de eliminar 'Hola':");
        imprimirLista(listaStrings);
    }

    /**
     * Metodo auxiliar para imprimir la lista.
     */
    
    private static <T> void imprimirLista(LinkedList<T> lista) {
        for (int i = 0; i < lista.size(); i++) {
            System.out.print(lista.get(i) + " ");
        }
        System.out.println();
    }
}
