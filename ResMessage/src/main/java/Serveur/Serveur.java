package Serveur;

import Common.Message;
import java.io.*;
import java.net.*;

public class Serveur {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Serveur <port>");
            return;
        }
        int port = Integer.parseInt(args[0]);
        runServer(port);
    }

    private static void runServer(int port) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Serveur lancé. En attente du client...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté.");

            Message message = new Message(clientSocket);
            message.receiveMessages("Client");
            message.sendMessages();

            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
