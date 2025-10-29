module Lab5_Fx_Wk8 {
    requires javafx.controls;
    requires javafx.fxml;

    opens application to javafx.graphics, javafx.fxml;
    exports application;
}
