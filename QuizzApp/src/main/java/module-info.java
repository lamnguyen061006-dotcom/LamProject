module com.nttl.quizzapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.nttl.quizzapp to javafx.fxml;
    exports com.nttl.quizzapp;
}
