package org.example.ordenamientos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Archivo {

    /**
     * Lee el archivo games.csv de videojuegos y lo transforma en una lista de objetos.
     * @param rutaArchivo Ubicación del archivo (ej: "games.csv")
     * @return ArrayList con objetos tipo Videojuego
     */
    public static ArrayList<Juego> cargarVideojuegos(String rutaArchivo) {
        ArrayList<Juego> lista = new ArrayList<>();

        // Expresión regular avanzada para separar por comas ignorando las que están dentro de comillas
        String regexCSV = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;
            boolean esPrimeraLinea = true;

            while ((linea = br.readLine()) != null) {

                // 1. Ignorar la línea de encabezados
                if (esPrimeraLinea) {
                    esPrimeraLinea = false;
                    continue;
                }

                // 2. Dividir la línea
                String[] columnas = linea.split(regexCSV, -1);

                if (columnas.length >= 14) {
                    try {
                        // 3. Extraer y procesar cada columna desplazando el índice +1
                        // columnas[0] es el ID/Índice numérico (lo ignoramos)

                        String title       = limpiarComillas(columnas[1]);
                        String releaseDate = limpiarComillas(columnas[2]);
                        String team        = limpiarComillas(columnas[3]);

                        // Procesar el Rating de forma segura
                        double rating = 0.0;
                        String ratingTexto = columnas[4].trim();
                        if (!ratingTexto.isEmpty()) {
                            rating = Double.parseDouble(ratingTexto);
                        }

                        // Columnas numéricas que pueden venir con 'K' o 'M'
                        int timesListed     = Juego.limpiarNumeroEntero(columnas[5]);
                        int numberOfReviews = Juego.limpiarNumeroEntero(columnas[6]);

                        String genres       = limpiarComillas(columnas[7]);
                        String summary      = limpiarComillas(columnas[8]);
                        String reviews      = limpiarComillas(columnas[9]);

                        int plays           = Juego.limpiarNumeroEntero(columnas[10]);
                        int playing         = Juego.limpiarNumeroEntero(columnas[11]);
                        int backlogs        = Juego.limpiarNumeroEntero(columnas[12]);
                        int wishlist       = Juego.limpiarNumeroEntero(columnas[13]);

                        // 4. Crear el objeto con la estructura limpia
                        Juego juego = new Juego(
                                title, releaseDate, team, rating, timesListed, numberOfReviews,
                                genres, summary, reviews, plays, playing, backlogs, wishlist
                        );

                        lista.add(juego);

                    } catch (Exception e) {
                        // Si una fila tiene un error de estructura aislado, se avisa y se continúa
                        System.out.println("Fila omitida por discrepancia de datos: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al abrir el archivo CSV: " + e.getMessage());
        }

        return lista;
    }

    private static String limpiarComillas(String texto) {
        if (texto == null) return "";
        texto = texto.trim();
        if (texto.startsWith("\"") && texto.endsWith("\"")) {
            texto = texto.substring(1, texto.length() - 1);
        }
        return texto.replace("\"\"", "\"");
    }
}