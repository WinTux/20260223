module com.wintux.j {
    requires javafx.controls;
    requires javafx.fxml;
	requires org.hibernate.orm.core;
	requires jakarta.persistence;
	requires javafx.base;
	requires java.naming; 

    opens com.wintux.j to javafx.fxml;
    opens com.wintux.j.Models to org.hibernate.orm.core, javafx.base;
    exports com.wintux.j;
    
    
}