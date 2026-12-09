module fr.ensisa.grapheditor {
    requires javafx.controls;
    requires javafx.fxml;

    opens fr.ensisa.grapheditor to javafx.fxml;
    opens fr.ensisa.grapheditor.controller to javafx.fxml;
    opens fr.ensisa.grapheditor.model to javafx.base;

    exports fr.ensisa.grapheditor;
    exports fr.ensisa.grapheditor.model;
}
