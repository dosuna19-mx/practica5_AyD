package org.example.ordenamientos;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DatosOrdenadosGraph {

    /**
     * Muestra la ventana con scroll para columnas numéricas.
     */
    public static void mostrar(String metrica, int[] datosNumericos) {
        String[] lineas = new String[datosNumericos.length];
        for (int i = 0; i < datosNumericos.length; i++) {
            lineas[i] = " " + (i + 1) + ". " + datosNumericos[i];
        }
        abrirVentana(metrica, lineas);
    }

    /**
     * Muestra la ventana con scroll para columnas de texto.
     */
    public static void mostrar(String metrica, String[] datosTexto) {
        String[] lineas = new String[datosTexto.length];
        for (int i = 0; i < datosTexto.length; i++) {
            String valor = (datosTexto[i] == null || datosTexto[i].trim().isEmpty()) ? "[Sin información]" : datosTexto[i];
            lineas[i] = " " + (i + 1) + ". " + valor;
        }
        abrirVentana(metrica, lineas);
    }

    /**
     * Construye la interfaz gráfica con el listado scrollable.
     */
    private static void abrirVentana(String metrica, String[] elementos) {
        Stage stage = new Stage();
        stage.setTitle("Datos Ordenados - " + metrica);

        // Título de la ventana
        Label lblTitulo = new Label("Resultados del Ordenamiento");
        lblTitulo.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #003366;");

        Label lblSub = new Label("Datos ordenados: " + metrica);
        lblSub.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-text-fill: #555555;");

        // Componente de lista (incluye Scroll automático y es altamente optimizado para rendimiento)
        ListView<String> listView = new ListView<>(FXCollections.observableArrayList(elementos));
        listView.setPrefHeight(380);
        listView.setStyle(
                "-fx-font-family: 'Arial';" +
                        "-fx-font-size: 13px;" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-color: #cccccc;" +
                        "-fx-border-radius: 6;"
        );

        // Layout contenedor
        VBox layout = new VBox(12, lblTitulo, lblSub, listView);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);
        layout.setStyle("-fx-background-color: #f4f7f6;"); // Fondo gris claro consistente con tu menú

        Scene scene = new Scene(layout, 450, 500);
        stage.setScene(scene);
        stage.setResizable(true); // Permitir al usuario estirar la ventana si lo desea
        stage.show();
    }
}
