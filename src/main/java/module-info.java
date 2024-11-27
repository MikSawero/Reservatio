module pl.polsl.lab.ms306698.reservatioapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires lombok;


    opens pl.polsl.lab.ms306698.reservatioapp.controller to javafx.fxml;
    opens pl.polsl.lab.ms306698.reservatioapp.view to javafx.fxml;
    
    exports pl.polsl.lab.ms306698.reservatioapp;
    exports pl.polsl.lab.ms306698.reservatioapp.controller;
    exports pl.polsl.lab.ms306698.reservatioapp.exceptions;
    exports pl.polsl.lab.ms306698.reservatioapp.model;
    exports pl.polsl.lab.ms306698.reservatioapp.view;
  }
