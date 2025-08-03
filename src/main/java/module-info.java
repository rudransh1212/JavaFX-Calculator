module com.example.rudransh12 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.rudransh12 to javafx.fxml;
    exports com.example.rudransh12;
}