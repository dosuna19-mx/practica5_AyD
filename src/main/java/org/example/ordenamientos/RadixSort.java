package org.example.ordenamientos;

public class RadixSort {

    /**
     * Método principal para iniciar el ordenamiento Radix Sort.
     * @param a El arreglo de enteros a ordenar
     */
    public static void ordenar(int[] a) {
        if (a == null || a.length <= 1) {
            return; // No hay nada que ordenar
        }

        // 1. Encontrar el número máximo en el arreglo para saber cuántos dígitos tiene
        int max = obtenerMaximo(a);

        // 2. Hacer el ordenamiento para cada dígito.
        // 'exp' representa la posición del dígito actual (1, 10, 100, etc.)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            ordenarPorConteo(a, exp);
        }
    }

    /**
     * Función auxiliar para encontrar el valor máximo del arreglo.
     */
    private static int obtenerMaximo(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    /**
     * Motor interno: Un Counting Sort modificado que ordena el arreglo
     * basándose únicamente en el dígito representado por 'exp'.
     */
    private static void ordenarPorConteo(int[] a, int exp) {
        int n = a.length;
        int[] resultado = new int[n]; // Arreglo de salida temporal
        int[] conteo = new int[10];   // Cubetas para los dígitos del 0 al 9

        // Inicializar el arreglo de conteo en 0 (Java lo hace por defecto, pero es buena práctica)
        for (int i = 0; i < 10; i++) {
            conteo[i] = 0;
        }

        // Almacenar la frecuencia de aparición de cada dígito en la posición actual
        for (int i = 0; i < n; i++) {
            int digito = (a[i] / exp) % 10;
            conteo[digito]++;
        }

        // Cambiar conteo[i] para que contenga la posición real de este dígito en el arreglo de salida
        for (int i = 1; i < 10; i++) {
            conteo[i] += conteo[i - 1];
        }

        // Construir el arreglo de salida recorriendo de atrás hacia adelante.
        // Esto es VITAL para mantener la estabilidad del algoritmo.
        for (int i = n - 1; i >= 0; i--) {
            int digito = (a[i] / exp) % 10;
            resultado[conteo[digito] - 1] = a[i];
            conteo[digito]--;
        }

        // Copiar el arreglo de resultado al arreglo original 'a'
        for (int i = 0; i < n; i++) {
            a[i] = resultado[i];
        }
    }
}