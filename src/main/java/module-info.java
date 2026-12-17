module com.example.firstprojet {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;


    opens com.example.firstprojet to javafx.fxml;
    exports com.example.firstprojet;
}
