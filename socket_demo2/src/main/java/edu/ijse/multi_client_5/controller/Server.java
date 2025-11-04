package edu.ijse.socket_demo2;

import javafx.application.Platform;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server {
    static ServerSocket serverSocket;
    static ArrayList<Socket> socketArrayList=new ArrayList<>();

    public static void main(String[] args) {
        try {
            serverSocket=new ServerSocket(2002);
            System.out.println("saver started");
            new Thread(()->{
                while(true){
                    try {
                        Socket socket=serverSocket.accept();
                        ClientHandler clientHandler=new ClientHandler(socket);
                        socketArrayList.add(socket);
                        new Thread(clientHandler).start();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }).start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized void Broadcaster(String type,String message,Socket socket){


        synchronized (socketArrayList){
            for(Socket sc:socketArrayList){
                if(!sc.equals(socket)){
                    try {
                        DataOutputStream dos=new DataOutputStream(sc.getOutputStream());
                        dos.writeUTF(type);
                        dos.writeUTF(message);
                        dos.flush();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}
