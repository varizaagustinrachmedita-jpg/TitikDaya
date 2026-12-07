module com.mycompany.titikdaya {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports com.mycompany.titikdaya;
    exports com.mycompany.titikdaya.view;
    exports com.mycompany.titikdaya.model;
    exports com.mycompany.titikdaya.controller;

    opens com.mycompany.titikdaya.view to javafx.fxml;
}