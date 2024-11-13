module pl.polsl.lab.ms306698.reservatioapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens pl.polsl.lab.ms306698.reservatioapp.controller to javafx.fxml;
    opens pl.polsl.lab.ms306698.reservatioapp.view to javafx.fxml;
    
    exports pl.polsl.lab.ms306698.reservatioapp;
    requires lombok;
}
