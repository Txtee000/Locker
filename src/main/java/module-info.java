module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jakarta.json.bind;
    requires javafx.graphics;
    requires jakarta.json;
    requires jdk.jdi;


    opens ku.cs.project681 to javafx.fxml;
    exports ku.cs.project681;
    exports ku.cs.controllers;
    opens ku.cs.controllers to javafx.fxml;
    exports ku.cs.models;
    opens ku.cs.models to javafx.base;

    exports ku.cs.controllers.components;
    opens ku.cs.controllers.components to javafx.fxml;
}