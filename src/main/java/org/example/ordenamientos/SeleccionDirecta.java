package org.example.ordenamientos;

public class SeleccionDirecta {

    /**
     * Ordena un arreglo de enteros utilizando el método de Selección Directa.
     * @param a El arreglo a ordenar
     */
    public static void ordenar(int[] a) {
        int n = a.length;

        // 1.- repetir con i=0 hasta n-2 (en Java equivale a "1 hasta n-1" del pseudocódigo)
        for (int i = 0; i < n - 1; i++) {
            int menor = a[i];
            int k = i;

            // 1.1 Repetir con j desde i+1 hasta n-1 (en Java el último índice válido es n-1)
            for (int j = i + 1; j < n; j++) {

                // 1.1.1 Si a[j] < menor entonces
                if (a[j] < menor) {
                    menor = a[j];
                    k = j;
                }
                // 1.1.2 Fin del paso 1.1.1
                // Nota: El incremento j=j+1 lo maneja automáticamente el ciclo 'for'
            }
            // 1.2 Fin del ciclo del paso 1.1

            // Hacer el intercambio de posiciones (Swap)
            a[k] = a[i];
            a[i] = menor;
        }
        // 2.- Fin del paso 1
    }

    public static void ordenar(String[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                // EXPLICACIÓN: Si a[j] va antes alfabéticamente que a[min], devuelve un número menor a 0
                if (a[j].compareTo(a[min]) < 0) {
                    min = j;
                }
            }
            // Intercambio
            String aux = a[i];
            a[i] = a[min];
            a[min] = aux;
        }
    }
}