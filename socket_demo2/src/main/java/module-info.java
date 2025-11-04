module edu.ijse.multi_client_5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.ijse.multi_client_5 to javafx.fxml;
    exports edu.ijse.multi_client_5;
}