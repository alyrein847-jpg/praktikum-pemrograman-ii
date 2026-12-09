module com.example.modul07 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.modul07 to javafx.fxml;
    opens com.example.modul07.controller to javafx.fxml;
    opens com.example.modul07.model to javafx.base;

    exports com.example.modul07;
}
