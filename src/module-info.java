module GestionSalaireOCP {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; 
    requires javafx.base;

    opens application to javafx.graphics, javafx.fxml;
    opens controller to javafx.fxml;
    opens models to javafx.base;
}