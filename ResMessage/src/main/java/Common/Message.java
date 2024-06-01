package Common;

import java.io.*;
import java.net.*;
import java.util.function.Consumer;

/**
 * La classe {@code Message} gère l'envoi et la réception de messages via un socket.
 */
public class Message {
    private BufferedReader in;
    private PrintWriter out;
    private BufferedReader consoleInput;

    /**
     * Initialise une nouvelle instance de {@code Message}.
     *
     * @param socket Le socket utilisé pour la communication.
     * @throws IOException Si une erreur d'entrée/sortie se produit lors de la création des flux.
     */
    public Message(Socket socket) throws IOException {
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        consoleInput = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Commence à recevoir des messages et les transmet au callback spécifié.
     *
     * @param sender Le nom de l'expéditeur (pour l'affichage des messages).
     * @param messageCallback Le callback appelé pour chaque message reçu.
     */
    public void receiveMessages(String sender, Consumer<String> messageCallback) {
        new Thread(() -> {
            String inputLine;
            try {
                while ((inputLine = in.readLine()) != null) {
                    messageCallback.accept(sender + ": " + inputLine);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    /**
     * Commence à lire les messages de la console et à les envoyer via le socket.
     */
    public void sendMessages() {
        String consoleInputLine;
        try {
            while ((consoleInputLine = consoleInput.readLine()) != null) {
                out.println(consoleInputLine);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Envoie un message spécifique via le socket.
     *
     * @param message Le message à envoyer.
     */
    public void sendMessage(String message) {
        out.println(message);
    }
}
