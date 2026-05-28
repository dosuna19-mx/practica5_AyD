package org.example.ordenamientos;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Arrays;

import javafx.application.Application;

public class MenuGraph extends Application {
    private ArrayList<Juego> inventario;

    @Override
    public void start(Stage primaryStage) {
        // Cargar los datos desde el CSV de forma segura antes de armar la interfaz
        inventario = Archivo.cargarVideojuegos("games.csv");

        if (inventario.isEmpty()) {
            System.out.println("Error crítico: No se pudo leer el archivo 'games.csv'. Asegúrate de que esté en la raíz.");
            return;
        }

        primaryStage.setTitle("Simulador de Algoritmos - Control Panel");

        // Título de la interfaz
        Label lblTitulo = new Label("Análisis Comparativo de Algoritmos");
        lblTitulo.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #003366;");

        Label lblSub = new Label("Selecciona una métrica del dataset para medir la eficiencia de ordenamiento:");
        lblSub.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-text-fill: #555555;");

        // Creación de los botones de opciones estilizados en azul y blanco
        Button btnPlays = crearBotonAzul("1. Ordenar por cantidad de Plays");
        Button btnWishlist = crearBotonAzul("2. Ordenar por cantidad de Wishlist");
        Button btnBacklogs = crearBotonAzul("3. Ordenar por cantidad de Backlogs");
        Button btnReviews = crearBotonAzul("4. Ordenar por Number of Reviews");
        Button btnGenres = crearBotonAzul("5. Ordenar por Géneros alfabéticamente");
        Button btnSummary = crearBotonAzul("6. Ordenar por Resumen alfabéticamente");
        Button btnReviewsText = crearBotonAzul("7. Ordenar por Reseñas alfabéticamente");

        // Asignación de acciones a los botones
        btnPlays.setOnAction(e -> procesarSeleccion("Plays (Cantidad de Jugadores)", 1));
        btnWishlist.setOnAction(e -> procesarSeleccion("Wishlist (Lista de Deseos)", 2));
        btnBacklogs.setOnAction(e -> procesarSeleccion("Backlogs (Juegos Acumulados)", 3));
        btnReviews.setOnAction(e -> procesarSeleccion("Number of Reviews (Reseñas)", 4));
        btnGenres.setOnAction(e -> procesarSeleccion("Genres (Géneros)", 5));
        btnSummary.setOnAction(e -> procesarSeleccion("Summary (Resumen)", 6));
        btnReviewsText.setOnAction(e -> procesarSeleccion("Reviews (Comentarios)", 7));

        // Layout estructurado verticalmente
        VBox layoutMenu = new VBox(15, lblTitulo, lblSub, btnPlays, btnWishlist, btnBacklogs, btnReviews, btnGenres, btnSummary, btnReviewsText);
        layoutMenu.setPadding(new Insets(40));
        layoutMenu.setAlignment(Pos.CENTER);
        layoutMenu.setStyle("-fx-background-color: #f4f7f6;"); // Fondo grisáceo muy claro y limpio

        Scene escenaMenu = new Scene(layoutMenu, 500, 450);
        primaryStage.setScene(escenaMenu);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Dispara la simulación lógica y le envía el arreglo de tiempos a la vista de gráficas.
     */
    private void procesarSeleccion(String metrica, int identificadorColumna) {
        // 1. Obtener los tiempos de ejecución y lanzar la gráfica actual
        double[] tiemposCalculados = AplicarMetodos.simular(inventario, identificadorColumna);
        VistaGraph.mostrar(metrica, tiemposCalculados);

        // 2. Obtener los datos ordenados de la columna y lanzar la ventana con Scroll
        Object datosOrdenados = AplicarMetodos.obtenerColumnaOrdenada(inventario, identificadorColumna);

        if (datosOrdenados instanceof int[]) {
            DatosOrdenadosGraph.mostrar(metrica, (int[]) datosOrdenados);
        } else if (datosOrdenados instanceof String[]) {
            DatosOrdenadosGraph.mostrar(metrica, (String[]) datosOrdenados);
        }
    }

    /**
     * Generador estético de botones con la paleta solicitada (Texto blanco, fondo azul corporativo)
     */
    private Button crearBotonAzul(String texto) {
        Button btn = new Button(texto);
        btn.setPrefWidth(350);
        btn.setPrefHeight(45);
        btn.setStyle(
                "-fx-background-color: #003366;" +       // Azul oscuro señorial
                        "-fx-text-fill: #ffffff;" +              // Letras blancas impecables
                        "-fx-font-family: 'Arial';" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        );

        // Efecto visual "hover" sutil para mejorar la experiencia de usuario
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #0056b3; -fx-text-fill: #ffffff; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #003366; -fx-text-fill: #ffffff; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;"));

        return btn;
    }


}