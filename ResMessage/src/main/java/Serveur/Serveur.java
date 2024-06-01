package Serveur;

import GUI.GraphGameFrame;
import Common.Message;
import java.io.*;
import java.net.*;
import javax.swing.*;

/**
 * La classe {@code Serveur} représente le serveur de l'application de jeu du graphe.
 * Elle gère la connexion du client et la communication avec celui-ci.
 */
public class Serveur {

    /**
     * Le point d'entrée du programme serveur.
     *
     * @param args Les arguments de la ligne de commande. Le premier argument doit être le port sur lequel le serveur écoute.
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Serveur <port>");
            return;
        }
        int port = Integer.parseInt(args[0]);

        // Lancer l'interface graphique du jeu dans le thread de dispatch d'événements
        SwingUtilities.invokeLater(() -> {
            GraphGameFrame gameFrame = new GraphGameFrame(1);
            new Thread(() -> runServer(port, gameFrame)).start();
        });
    }

    /**
     * Exécute le serveur en écoutant sur le port spécifié et gère la communication avec le client.
     *
     * @param port Le port sur lequel le serveur écoute les connexions entrantes.
     * @param gameFrame La fenêtre de l'interface graphique du jeu.
     */
    private static void runServer(int port, GraphGameFrame gameFrame) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Serveur lancé. En attente du client...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté.");

            Message message = new Message(clientSocket);
            gameFrame.setMessageHandler(message);
            message.receiveMessages("Joueur 2", gameFrame::appendMessage);
            message.sendMessages();

            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
