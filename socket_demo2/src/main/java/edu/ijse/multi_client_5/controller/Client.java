package edu.ijse.socket_demo2.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class Client implements Initializable {

    Socket socket;
    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;

    @FXML
    private TextField textF;

    @FXML
    private VBox vbox;

    @FXML
    void send(ActionEvent event) {
        String type ="TEXT";
       String msg = textF.getText().trim();

        try {
            dataOutputStream.writeUTF(type);
            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();

            Platform.runLater(() -> {
                Label label = new Label("Me: " + msg);
                label.setStyle("-fx-text-fill: blue; -fx-font-weight: bold;");
                vbox.getChildren().add(label);
            });

            textF.clear();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            socket=new Socket("localhost",2002);
            dataInputStream=new DataInputStream(socket.getInputStream());
            dataOutputStream=new DataOutputStream(socket.getOutputStream());
            new Thread(()->{
               while(true){
                   try {
                       String type=dataInputStream.readUTF();
                       if(type.equalsIgnoreCase("TEXT")){
                           String text=dataInputStream.readUTF();
                           if(text.equals("EXIT")){
                               Platform.runLater(()->{
                                   vbox.getChildren().add(new Label("client exited"));
                               });
                               break;
                           }
                           Platform.runLater(()->{
                               Label label = new Label("client: " + text);
                               label.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

                              vbox.getChildren().add(label);
                           });
                       }else if(type.equalsIgnoreCase("IMAGE")){
                           int length = dataInputStream.readInt();
                           byte[] bytes = new byte[length];
                           dataInputStream.readFully(bytes);
                           ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
                           Image image=new Image(bais);
                           Platform.runLater(()->{
                              vbox.getChildren().add(new ImageView(image));
                           });
                       }
                   } catch (IOException e) {
                       throw new RuntimeException(e);
                   }
               }
            }).start();
            
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
