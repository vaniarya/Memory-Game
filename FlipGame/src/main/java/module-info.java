module com.example.flipgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.flipgame to javafx.fxml;
    exports com.example.flipgame;
}