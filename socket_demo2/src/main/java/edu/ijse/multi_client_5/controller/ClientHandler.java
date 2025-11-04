package edu.ijse.socket_demo2;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable {
    Socket socket;
    DataInputStream dis;

    ClientHandler(Socket socket) {
        this.socket=socket;
        try {
            dis=new DataInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                String type = dis.readUTF();
                String message = dis.readUTF();
                System.out.println("Received from " + socket.getInetAddress() + ": " + message);
                Server.Broadcaster(type, message, socket);
            }
        } catch (IOException e) {
            System.out.println("Client disconnected: " + socket.getInetAddress());
            Server.socketArrayList.remove(socket);
        }
    }
}
