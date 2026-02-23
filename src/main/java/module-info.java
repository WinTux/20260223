module com.wintux.j {
    requires javafx.controls;
    requires javafx.fxml;
	requires org.hibernate.orm.core;
	requires jakarta.persistence;

    opens com.wintux.j to javafx.fxml;
    exports com.wintux.j;
}