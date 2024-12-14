module org.example.view {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.example.model;
    requires org.apache.commons.lang3;

    opens org.example.view to javafx.fxml;
    exports org.example.view;
}
