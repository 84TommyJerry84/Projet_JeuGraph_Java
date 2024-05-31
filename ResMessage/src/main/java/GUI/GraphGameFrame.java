package GUI;

import javax.swing.*;
import java.awt.*;

public class GraphGameFrame extends JFrame {
    public GraphGameFrame(int playerNumber) {
        setTitle("Jeu du Graphe - Joueur " + playerNumber);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Créer les composants
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Panel du jeu (à gauche)
        JPanel gamePanel = new JPanel();
        gamePanel.setBackground(Color.lightGray);
        mainPanel.add(gamePanel, BorderLayout.CENTER);
        
        // Panel des options (à droite)
        JPanel optionsPanel = new JPanel(new BorderLayout());
        JButton optionsButton = new JButton("Options");
        optionsPanel.add(optionsButton, BorderLayout.NORTH);
        
        // Panel du tchat (en bas)
        JPanel chatPanel = new JPanel(new BorderLayout());
        JTextArea chatArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(chatArea);
        JTextField messageField = new JTextField();
        messageField.setBackground(Color.red);
        JButton sendButton = new JButton("Envoyer");
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(scrollPane, BorderLayout.CENTER);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);
        
        // Ajustement de la largeur du panneau de chat
        chatPanel.setPreferredSize(new Dimension(200, chatPanel.getPreferredSize().height));
        
        optionsPanel.add(chatPanel, BorderLayout.CENTER);
        
        mainPanel.add(optionsPanel, BorderLayout.EAST);
        
        getContentPane().add(mainPanel);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
