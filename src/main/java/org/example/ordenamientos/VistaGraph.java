package org.example.ordenamientos;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VistaGraph {

    public static void mostrar(String metrica, double[] tiempos) {
        Stage stage = new Stage();
        stage.setTitle("Reporte de Rendimiento - " + metrica);

        // Configurar los ejes del gráfico
        CategoryAxis ejeX = new CategoryAxis();
        ejeX.setLabel("Algoritmos de Ordenamiento");

        NumberAxis ejeY = new NumberAxis();
        ejeY.setLabel("Tiempo de Ejecución (Milisegundos)");

        BarChart<String, Number> graficoBarras = new BarChart<>(ejeX, ejeY);
        graficoBarras.setTitle("Comparativa de Tiempos para: " + metrica);
        graficoBarras.setLegendVisible(false);

        // ─────────────────────────────────────────────────────────────────
        // 1. CONTROL DEL GROSOR DE LAS BARRAS
        // ─────────────────────────────────────────────────────────────────
        // Aumentar el espacio entre categorías obliga a las barras a encoger
        // su grosor horizontal, haciéndolas lucir delgadas y estéticas.
        graficoBarras.setCategoryGap(60.0);
        graficoBarras.setBarGap(10.0);

        // Alimentar el gráfico con los datos
        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        // Creamos cada Data individualmente para poder asignarle un color propio después
        XYChart.Data<String, Number> d1 = new XYChart.Data<>("Selección Directa", tiempos[0]);
        XYChart.Data<String, Number> d2 = new XYChart.Data<>("QuickSort", tiempos[1]);
        XYChart.Data<String, Number> d3 = new XYChart.Data<>("MergeSort", tiempos[2]);
        XYChart.Data<String, Number> d4 = new XYChart.Data<>("ShellSort", tiempos[3]);
        XYChart.Data<String, Number> d5 = new XYChart.Data<>("RadixSort", tiempos[4]);
        XYChart.Data<String, Number> d6 = new XYChart.Data<>("Java Arrays.sort", tiempos[5]);
        XYChart.Data<String, Number> d7 = new XYChart.Data<>("ParallelSort", tiempos[6]);

        serie.getData().addAll(d1, d2, d3, d4, d5, d6, d7);
        graficoBarras.getData().add(serie);

        // ─────────────────────────────────────────────────────────────────
        // 2. CONTROL DEL COLOR DE LAS BARRAS (Paleta de Azules)
        // ─────────────────────────────────────────────────────────────────
        // Modificamos el nodo visual interno una vez que se añade a la serie.
        // Usamos una degradación desde azul marino oscuro hasta azul eléctrico vivo.
        d1.getNode().setStyle("-fx-bar-fill: #002244;"); // Selección Directa (Azul muy oscuro)
        d2.getNode().setStyle("-fx-bar-fill: #003366;"); // QuickSort
        d3.getNode().setStyle("-fx-bar-fill: #004488;"); // MergeSort
        d4.getNode().setStyle("-fx-bar-fill: #0055aa;"); // ShellSort
        d5.getNode().setStyle("-fx-bar-fill: #0066cc;"); // RadixSort
        d6.getNode().setStyle("-fx-bar-fill: #3399ff;"); // Java Arrays.sort (Azul claro/vivo)
        d7.getNode().setStyle("-fx-bar-fill: #00bfff;");

        // Botón elegante para cerrar la ventana modal y regresar al menú
        Button btnCerrar = new Button("Regresar al Menú");
        btnCerrar.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand; -fx-padding: 10 20 10 20; -fx-background-radius: 5;");
        btnCerrar.setOnAction(e -> stage.close());

        // Efecto hover para el botón de regreso
        btnCerrar.setOnMouseEntered(e -> btnCerrar.setStyle("-fx-background-color: #0056b3; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand; -fx-padding: 10 20 10 20; -fx-background-radius: 5;"));
        btnCerrar.setOnMouseExited(e -> btnCerrar.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand; -fx-padding: 10 20 10 20; -fx-background-radius: 5;"));

        VBox layout = new VBox(20, graficoBarras, btnCerrar);
        layout.setPadding(new Insets(24));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(layout, 1024, 768);
        stage.setScene(scene);
        stage.setMaximized(true); // Abarcar toda la pantalla automáticamente
        stage.show();
    }
}