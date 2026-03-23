module com.example.lab4_fx {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports com.example.lab4_fx.GUI;
    exports com.example.lab4_fx.Console;
    exports com.example.lab4_fx.Core;
    exports com.example.lab4_fx.Models;

    opens com.example.lab4_fx.GUI to javafx.fxml, javafx.graphics;
}