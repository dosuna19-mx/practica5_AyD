package org.example.ordenamientos;

public class MergeSort {

    public static void ordenar(int[] a) {
        if (a == null || a.length <= 1) {
            return; // No hay nada que ordenar
        }
        mergeSort(a, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int izq, int der) {
        // Caso base: si izq es menor que der, significa que el sub-arreglo tiene al menos 2 elementos
        if (izq < der) {
            // Encontrar el punto medio
            int medio = izq + (der - izq) / 2;

            // Ordenar la primera mitad (izquierda)
            mergeSort(a, izq, medio);

            // Ordenar la segunda mitad (derecha)
            mergeSort(a, medio + 1, der);

            // Fusionar las dos mitades ordenadas
            merge(a, izq, medio, der);
        }
    }

    private static void merge(int[] a, int izq, int medio, int der) {
        // Calcular los tamaños de los dos sub-arreglos a fusionar
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        // Crear arreglos temporales (auxiliares) para copiar los datos
        int[] izquierda = new int[n1];
        int[] derecha = new int[n2];

        // Copiar los datos de las mitades correspondientes a los arreglos temporales
        for (int i = 0; i < n1; i++) {
            izquierda[i] = a[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = a[medio + 1 + j];
        }

        // Índices iniciales para recorrer los arreglos temporales y el original
        int i = 0;   // Índice para el sub-arreglo izquierdo
        int j = 0;   // Índice para el sub-arreglo derecho
        int k = izq; // Índice para el arreglo original 'a'

        // Mezclar los elementos comparándolos uno a uno
        while (i < n1 && j < n2) {
            if (izquierda[i] <= derecha[j]) {
                a[k] = izquierda[i];
                i++;
            } else {
                a[k] = derecha[j];
                j++;
            }
            k++;
        }

        // Si quedaron elementos por copiar en el sub-arreglo izquierdo, los vaciamos
        while (i < n1) {
            a[k] = izquierda[i];
            i++;
            k++;
        }

        // Si quedaron elementos por copiar en el sub-arreglo derecho, los vaciamos
        while (j < n2) {
            a[k] = derecha[j];
            j++;
            k++;
        }
    }


    public static void ordenar(String[] a) {
        if (a == null || a.length <= 1) return;
        mergeSort(a, 0, a.length - 1);
    }

    private static void mergeSort(String[] a, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            mergeSort(a, izq, medio);
            mergeSort(a, medio + 1, der);
            merge(a, izq, medio, der);
        }
    }

    // PARTE DEDICADA A STRINGS

    private static void merge(String[] a, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        String[] izquierda = new String[n1];
        String[] derecha = new String[n2];

        for (int i = 0; i < n1; i++) izquierda[i] = a[izq + i];
        for (int j = 0; j < n2; j++) derecha[j] = a[medio + 1 + j];

        int i = 0, j = 0, k = izq;
        while (i < n1 && j < n2) {
            // Reemplazamos (izquierda[i] <= derecha[j]) por compareTo
            if (izquierda[i].compareTo(derecha[j]) <= 0) {
                a[k] = izquierda[i];
                i++;
            } else {
                a[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < n1) { a[k] = izquierda[i]; i++; k++; }
        while (j < n2) { a[k] = derecha[j]; j++; k++; }
    }
}