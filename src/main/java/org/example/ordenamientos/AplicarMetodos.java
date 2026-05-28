package org.example.ordenamientos;

import java.util.ArrayList;
import java.util.Arrays;

public class AplicarMetodos {

    /**
     * Ejecuta los algoritmos sobre la columna seleccionada y devuelve sus tiempos promedio en ms.
     * * Opciones numéricas: 1=Plays, 2=Wishlist, 3=Backlogs, 4=NumberOfReviews
     * Opciones de texto:   5=Genres, 6=Summary, 7=Reviews
     * * Índices del arreglo retornado (Tamaño 7):
     * [0]=Selección, [1]=QuickSort, [2]=MergeSort, [3]=ShellSort, [4]=RadixSort, [5]=Arrays.sort, [6]=Arrays.parallelSort
     */
    public static double[] simular(ArrayList<Juego> inventario, int opcion) {
        // Tamaño 7 para dar cabida a todos los métodos solicitados
        double[] tiempos = new double[7];

        // Configuración del Benchmark Estadístico
        int totalEjecuciones = 50; // Veces que se correrá cada algoritmo consecutivamente
        int descartarAlInicio = 5; // Primeras vueltas erráticas que ignoraremos (Calentamiento)
        int iteracionesValidas = totalEjecuciones - descartarAlInicio;

        // =========================================================================
        // MODALIDAD A: ORDENAMIENTO DE NÚMEROS (int[])
        // =========================================================================
        if (opcion >= 1 && opcion <= 4) {
            int[] arregloOriginal = extraerColumnaNumerica(inventario, opcion);
            int N = arregloOriginal.length;

            // CREAMOS EL ARREGLO DE TRABAJO UNA SOLA VEZ (REUTILIZABLE)
            int[] arregloTrabajo = new int[N];

            // 0. Selección Directa
            long acumuladoSeleccion = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N); // Copia ultra rápida sin pedir memoria nueva
                long inicio = System.nanoTime();
                SeleccionDirecta.ordenar(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoSeleccion += (fin - inicio);
            }
            tiempos[0] = (acumuladoSeleccion / (double) iteracionesValidas) / 1e6;

            // 1. QuickSort
            long acumuladoQuick = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                QuickSort.ordenar(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoQuick += (fin - inicio);
            }
            tiempos[1] = (acumuladoQuick / (double) iteracionesValidas) / 1e6;

            // 2. MergeSort
            long acumuladoMerge = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                MergeSort.ordenar(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoMerge += (fin - inicio);
            }
            tiempos[2] = (acumuladoMerge / (double) iteracionesValidas) / 1e6;

            // 3. ShellSort
            long acumuladoShell = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                ShellSort.ordenar(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoShell += (fin - inicio);
            }
            tiempos[3] = (acumuladoShell / (double) iteracionesValidas) / 1e6;

            // 4. RadixSort
            long acumuladoRadix = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                RadixSort.ordenar(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoRadix += (fin - inicio);
            }
            tiempos[4] = (acumuladoRadix / (double) iteracionesValidas) / 1e6;

            // 5. Java Arrays.sort (Secuencial)
            long acumuladoJavaSort = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                Arrays.sort(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoJavaSort += (fin - inicio);
            }
            tiempos[5] = (acumuladoJavaSort / (double) iteracionesValidas) / 1e6;

            // 6. Java Arrays.parallelSort (Multihilo)
            long acumuladoJavaParallel = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginal, 0, arregloTrabajo, 0, N);
                long inicio = System.nanoTime();
                Arrays.parallelSort(arregloTrabajo);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoJavaParallel += (fin - inicio);
            }
            tiempos[6] = (acumuladoJavaParallel / (double) iteracionesValidas) / 1e6;
        }

        // =========================================================================
        // MODALIDAD B: ORDENAMIENTO DE TEXTO (String[])
        // =========================================================================
        else if (opcion >= 5 && opcion <= 7) {
            String[] arregloOriginalTexto = extraerColumnaTexto(inventario, opcion);
            int NTexto = arregloOriginalTexto.length;

            String[] arregloTrabajoTexto = new String[NTexto];

            // 0. Selección Directa (Texto)
            long acumuladoSeleccionTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto); // Re-vincula referencias sin crear memoria
                long inicio = System.nanoTime();
                SeleccionDirecta.ordenar(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoSeleccionTxt += (fin - inicio);
            }
            tiempos[0] = (acumuladoSeleccionTxt / (double) iteracionesValidas) / 1e6;

            // 1. QuickSort (Texto)
            long acumuladoQuickTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto);
                long inicio = System.nanoTime();
                QuickSort.ordenar(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoQuickTxt += (fin - inicio);
            }
            tiempos[1] = (acumuladoQuickTxt / (double) iteracionesValidas) / 1e6;

            // 2. MergeSort (Texto)
            long acumuladoMergeTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto);
                long inicio = System.nanoTime();
                MergeSort.ordenar(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoMergeTxt += (fin - inicio);
            }
            tiempos[2] = (acumuladoMergeTxt / (double) iteracionesValidas) / 1e6;

            // 3. ShellSort (Texto)
            long acumuladoShellTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto);
                long inicio = System.nanoTime();
                ShellSort.ordenar(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoShellTxt += (fin - inicio);
            }
            tiempos[3] = (acumuladoShellTxt / (double) iteracionesValidas) / 1e6;

            // 4. RadixSort (No aplica a cadenas de texto, se marca como 0.0)
            tiempos[4] = 0.0;

            // 5. Java Arrays.sort (Texto Secuencial)
            long acumuladoJavaSortTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto);
                long inicio = System.nanoTime();
                Arrays.sort(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoJavaSortTxt += (fin - inicio);
            }
            tiempos[5] = (acumuladoJavaSortTxt / (double) iteracionesValidas) / 1e6;

            // 6. Java Arrays.parallelSort (Texto Multihilo)
            long acumuladoJavaParallelTxt = 0;
            for (int i = 0; i < totalEjecuciones; i++) {
                System.arraycopy(arregloOriginalTexto, 0, arregloTrabajoTexto, 0, NTexto);
                long inicio = System.nanoTime();
                Arrays.parallelSort(arregloTrabajoTexto);
                long fin = System.nanoTime();
                if (i >= descartarAlInicio) acumuladoJavaParallelTxt += (fin - inicio);
            }
            tiempos[6] = (acumuladoJavaParallelTxt / (double) iteracionesValidas) / 1e6;
        }

        return tiempos;
    }

    /**
     * Extractor exclusivo para métricas numéricas
     */
    private static int[] extraerColumnaNumerica(ArrayList<Juego> lista, int opcion) {
        int[] arreglo = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            switch (opcion) {
                case 1: arreglo[i] = lista.get(i).getPlays(); break;
                case 2: arreglo[i] = lista.get(i).getWishlist(); break;
                case 3: arreglo[i] = lista.get(i).getBacklogs(); break;
                case 4: arreglo[i] = lista.get(i).getNumberOfReviews(); break;
                default: arreglo[i] = lista.get(i).getPlays(); break;
            }
        }
        return arreglo;
    }

    /**
     * Extractor exclusivo para campos de texto (String)
     */
    private static String[] extraerColumnaTexto(ArrayList<Juego> lista, int opcion) {
        String[] arreglo = new String[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            switch (opcion) {
                case 5: arreglo[i] = lista.get(i).getGenres(); break;
                case 6: arreglo[i] = lista.get(i).getSummary(); break;
                case 7: arreglo[i] = lista.get(i).getReviews(); break;
                default: arreglo[i] = lista.get(i).getGenres(); break;
            }
            if (arreglo[i] == null) {
                arreglo[i] = "";
            }
        }
        return arreglo;
    }

    public static Object obtenerColumnaOrdenada(ArrayList<Juego> inventario, int opcion) {
        if (opcion >= 1 && opcion <= 4) {
            int[] arr = extraerColumnaNumerica(inventario, opcion);
            Arrays.sort(arr);
            return arr;
        } else if (opcion >= 5 && opcion <= 7) {
            String[] arr = extraerColumnaTexto(inventario, opcion);
            Arrays.sort(arr);
            return arr;
        }
        return null;
    }
}