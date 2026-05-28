package org.example.ordenamientos;

public class ShellSort {

    /**
     * Ordena un arreglo de enteros utilizando el método Shell Sort
     * basado exactamente en el pseudocódigo de pasadas por bandera.
     * @param a El arreglo a ordenar
     */
    public static void ordenar(int[] a) {
        int n = a.length;

        // 1.- Hacer inter = n + 1 (Ajustado para la lógica del ciclo en base 0)
        // Usamos directamente 'n' para que al dividirse entre 2 empiece en la mitad del arreglo.
        int inter = n;

        // 2.- Repetir mientras(inter > 1)
        while (inter > 1) {
            // Hacer inter = parte_entera(inter entre 2)
            inter = inter / 2;
            int band = 1;

            // 2.1 Repetir mientras (band == 1)
            while (band == 1) {
                // Hacer band = 0 e i = 0 (Ajuste a Base 0 de Java: i=0 en vez de i=1)
                band = 0;
                int i = 0;

                // 2.1.1 Repetir mientras ((i + inter) < n)
                // (En Java cambiamos '≤ n' por '< n' porque los índices van de 0 a n-1)
                while ((i + inter) < n) {

                    // 2.1.1.1 Si a[i] > a[i+inter] entonces
                    if (a[i] > a[i + inter]) {
                        // Hacer el intercambio (Swap)
                        int aux = a[i];
                        a[i] = a[i + inter];
                        a[i + inter] = aux;

                        // Hacer band = 1
                        band = 1;
                    }
                    // 2.1.1.2 // Fin de 2.1.1.1

                    // Hacer i = i + 1
                    i = i + 1;
                }
                // 2.1.2 // Fin de 2.1.1
            }
            // 2.2 // Fin de 2.1
        }
        // 3. // Fin de 2
    }

    public static void ordenar(String[] a) {
        int n = a.length;
        int inter = n;

        while (inter > 1) {
            inter = inter / 2;
            int band = 1;

            while (band == 1) {
                band = 0;
                int i = 0;

                while ((i + inter) < n) {
                    // Reemplazamos (a[i] > a[i + inter]) por compareTo
                    if (a[i].compareTo(a[i + inter]) > 0) {
                        String aux = a[i];
                        a[i] = a[i + inter];
                        a[i + inter] = aux;
                        band = 1;
                    }
                    i = i + 1;
                }
            }
        }
    }
}
