module uk.ac.nclan.myapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens uk.ac.nclan.myapp to javafx.fxml;
    exports uk.ac.nclan.myapp;
}