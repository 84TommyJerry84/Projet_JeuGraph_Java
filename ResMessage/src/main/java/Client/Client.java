package Client;

import GUI.GraphGameFrame;
import Common.Message;

import java.io.*;
import java.net.*;
import javax.swing.*;

/**
 * La classe {@code Client} représente le client de l'application de jeu du graphe.
 * Elle gère la connexion au serveur et la communication avec celui-ci.
 */
public class Client {

    /**
     * Le point d'entrée du programme client.
     *
     * @param args Les arguments de la ligne de commande. Le premier argument doit être l'adresse IP du serveur et le second le port sur lequel le serveur écoute.
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java Client <serverIP> <port>");
            return;
        }
        String serverIP = args[0];
        int port = Integer.parseInt(args[1]);
        
        // Lancer l'interface graphique du jeu dans le thread de dispatch d'événements
        SwingUtilities.invokeLater(() -> {
            GraphGameFrame gameFrame = new GraphGameFrame(2);
            new Thread(() -> runClient(serverIP, port, gameFrame)).start();
        });
    }

    /**
     * Exécute le client en se connectant au serveur à l'adresse IP et au port spécifiés, et gère la communication avec le serveur.
     *
     * @param serverIP L'adresse IP du serveur.
     * @param port Le port sur lequel le serveur écoute.
     * @param gameFrame La fenêtre de l'interface graphique du jeu.
     */
    private static void runClient(String serverIP, int port, GraphGameFrame gameFrame) {
        try {
            Socket socket = new Socket(serverIP, port);
            System.out.println("Connecté au serveur.");

            Message message = new Message(socket);
            gameFrame.setMessageHandler(message);
            message.receiveMessages("Joueur 1", gameFrame::appendMessage);
            message.sendMessages();

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
