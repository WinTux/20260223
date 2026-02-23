module com.wintux.j {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.wintux.j to javafx.fxml;
    exports com.wintux.j;
}