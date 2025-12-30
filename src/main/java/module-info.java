module com.example.mobilebanking {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens com.example.mobilebanking to javafx.fxml;
    exports com.example.mobilebanking;
    exports com.example.mobilebanking.controller;
    opens com.example.mobilebanking.controller to javafx.fxml;
    exports com.example.mobilebanking.model;
    opens com.example.mobilebanking.model to javafx.fxml, com.google.gson;
}