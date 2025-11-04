package edu.ijse.socket_demo2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


    public class ClientLauncher extends Application {
        @Override
        public void start(Stage stage) throws Exception {
            Scene scene=new Scene(FXMLLoader.load(getClass().getResource("/client.fxml")));
            stage.setScene(scene);
            stage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }

