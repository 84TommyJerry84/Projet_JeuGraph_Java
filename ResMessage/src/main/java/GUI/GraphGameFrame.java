package GUI;

import Common.Message;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe {@code GraphGameFrame} représente la fenêtre principale du jeu de graphe.
 * Elle contient le panneau de jeu, le panneau des options et le panneau de chat.
 */
public class GraphGameFrame extends JFrame {
    
    private JTextArea chatArea;
    private JTextField messageField;
    private Message messageHandler;
    
    /**
     * Constructeur de la fenêtre de jeu.
     *
     * @param playerNumber Le numéro du joueur (1 ou 2).
     */
    public GraphGameFrame(int playerNumber) {
        
        setTitle("Jeu du Graphe - Joueur " + playerNumber);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Créer les composants
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Panel du jeu (à gauche)
        JPanel gamePanel = new JPanel();
        mainPanel.add(gamePanel, BorderLayout.CENTER);
        
        // Panel des options (à droite)
        JPanel optionsPanel = new JPanel(new BorderLayout());
        JButton optionsButton = new JButton("Options");
        optionsPanel.add(optionsButton, BorderLayout.NORTH);
        
        // Panel du tchat (en bas)
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(chatArea);
        messageField = new JTextField();
        JButton sendButton = new JButton("Envoyer");
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(scrollPane, BorderLayout.CENTER);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);
        
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });
        
        // Ajustement de la largeur du panneau de chat
        chatPanel.setPreferredSize(new Dimension(200, chatPanel.getPreferredSize().height));
        
        optionsPanel.add(chatPanel, BorderLayout.CENTER);        
        mainPanel.add(optionsPanel, BorderLayout.EAST);       
        getContentPane().add(mainPanel);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    /**
     * Définit le gestionnaire de messages utilisé pour l'envoi et la réception de messages.
     *
     * @param messageHandler L'objet {@code Message} qui gère la communication.
     */
    public void setMessageHandler(Message messageHandler) {
        this.messageHandler = messageHandler;
    }  
    
    /**
     * Envoie un message tapé par l'utilisateur.
     *
     * @param playerNumber Le numéro du joueur (1 ou 2).
     */
    private void sendMessage() {
        String message = messageField.getText();
        if (!message.isEmpty()) {
            appendMessage("Vous: " + message);
            messageField.setText("");
            messageHandler.sendMessage(message);
        }
    }
        
    /**
     * Ajoute un message à la zone de texte du chat.
     *
     * @param message Le message à ajouter.
     */
    public void appendMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(message + "\n");
        });
    }
}
