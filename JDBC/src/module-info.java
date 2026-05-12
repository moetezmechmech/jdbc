module application {
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    
    exports application;
    exports application.controller;
    opens application;
    opens application.controller;
}
