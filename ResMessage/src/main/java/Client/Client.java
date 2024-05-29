package Client;

import Common.Message;
import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java Client <serverIP> <port>");
            return;
        }
        String serverIP = args[0];
        int port = Integer.parseInt(args[1]);
        runClient(serverIP, port);
    }

    private static void runClient(String serverIP, int port) {
        try {
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connecté au serveur.");

            Message message = new Message(socket);
            message.receiveMessages("Serveur");
            message.sendMessages();

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
