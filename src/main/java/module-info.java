module org.example.ordenamientos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.ordenamientos to javafx.fxml;
    exports org.example.ordenamientos;
}