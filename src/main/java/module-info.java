module reservatio {
    requires javafx.fxml;
    requires javafx.controls;
    requires javafx.graphics;
    
    
    opens pl.polsl.lab.ms306698.reservatio.view to javafx.fxml; 
    
    exports pl.polsl.lab.ms306698.reservatio.controller;
    exports pl.polsl.lab.ms306698.reservatio.exceptions;
    exports pl.polsl.lab.ms306698.reservatio.model;
    exports pl.polsl.lab.ms306698.reservatio.view;
}
