package org.example.ordenamientos;

public class QuickSort {

    /**
     * Método principal para iniciar el ordenamiento QuickSort.
     * @param a El arreglo de enteros a ordenar
     */
    public static void ordenar(int[] a) {
        if (a == null || a.length <= 1) {
            return; // No hay nada que ordenar
        }
        // Ajuste a Base 0: de 0 hasta N-1 (a.length - 1)
        recursivo(a, 0, a.length - 1);
    }

    /**
     * Método recursivo interno que realiza la partición y el ordenamiento.
     */
    private static void recursivo(int[] a, int ini, int fin) {
        int izq = ini;
        int der = fin;
        int pos = ini;
        boolean band = true;

        // 2.- Repetir mientras(band == v)
        while (band) {
            band = false; // Hacer band = F

            // 2.1 Repetir mientras(A[pos] <= A[der] y pos <> der)
            while (a[pos] <= a[der] && pos != der) {
                der = der - 1;
            }

            // 2.3 Si pos <> der entonces
            if (pos != der) {
                // Hacer aux=A[pos], A[pos]=A[der], A[der]=aux y pos=der
                int aux = a[pos];
                a[pos] = a[der];
                a[der] = aux;
                pos = der;

                // 2.3.1 Repetir mientras(A[pos] >= A[izq] y pos <> izq)
                while (a[pos] >= a[izq] && pos != izq) {
                    izq = izq + 1;
                }

                // 2.3.3 Si pos <> izq entonces
                if (pos != izq) {
                    band = true;
                    // Hacer aux=A[pos], A[pos]=A[izq], A[izq]=aux y pos=izq
                    aux = a[pos];
                    a[pos] = a[izq];
                    a[izq] = aux;
                    pos = izq;
                }
            }
        } // 3.- Fin del ciclo paso 2

        // 4.- Si (pos - 1) > ini entonces
        if ((pos - 1) > ini) {
            recursivo(a, ini, pos - 1); // Llamada recursiva sub-arreglo izquierdo
        }

        // 6.- Si fin > (pos + 1) entonces
        if (fin > (pos + 1)) {
            recursivo(a, pos + 1, fin); // Llamada recursiva sub-arreglo derecho
        }
    }

    // PARTE DEDICADA A STRINGS

    public static void ordenar(String[] a) {
        if (a == null || a.length <= 1) return;
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(String[] a, int izq, int der) {
        if (izq < der) {
            int pivoteIdx = particion(a, izq, der);
            quickSort(a, izq, pivoteIdx - 1);
            quickSort(a, pivoteIdx + 1, der);
        }
    }

    private static int particion(String[] a, int izq, int der) {
        String pivote = a[der];
        int i = izq - 1;
        for (int j = izq; j < der; j++) {
            // Reemplazamos (a[j] <= pivote) por compareTo
            if (a[j].compareTo(pivote) <= 0) {
                i++;
                String aux = a[i];
                a[i] = a[j];
                a[j] = aux;
            }
        }
        String aux = a[i + 1];
        a[i + 1] = a[der];
        a[der] = aux;
        return i + 1;
    }
}