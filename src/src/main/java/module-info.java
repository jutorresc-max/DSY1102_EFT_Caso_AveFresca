module com.mycompany.avefresca {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mycompany.avefresca to javafx.fxml;
    exports com.mycompany.avefresca;
    exports com.mycompany.avefresca.model;
    exports com.mycompany.avefresca.dao;
    
    
}
