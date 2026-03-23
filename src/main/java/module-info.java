module com.example.apiproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;

    opens com.example.apiproject to javafx.fxml;
    opens com.example.apiproject.controller to javafx.fxml;

    exports com.example.apiproject;
}