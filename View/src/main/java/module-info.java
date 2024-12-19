module org.example.view {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.example.model;
    requires org.apache.commons.lang3;
    requires java.desktop;

    opens org.example.view to javafx.fxml;
    exports org.example.view;
}
