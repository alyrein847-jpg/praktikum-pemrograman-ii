module com.example.modul06 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.modul06 to javafx.fxml;
    exports com.example.modul06;
}