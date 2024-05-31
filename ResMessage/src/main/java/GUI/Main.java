package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        // Configuration de l'interface utilisateur dans le thread de dispatch d'événements
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        // Créer la fenêtre principale
        JFrame frame = new JFrame("Accueil");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        
        // Créer les boutons
        JButton createGameButton = new JButton("Créer une partie");
        JButton joinGameButton = new JButton("Rejoindre une partie");
        
        // Ajouter des écouteurs d'événements pour les boutons
        createGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Ouvrir la fenêtre de création de partie
                CreateGameFrame createGameFrame = new CreateGameFrame();
            }
        });
        
        joinGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Ouvrir la fenêtre de rejoindre une partie
                JoinGameFrame joinGameFrame = new JoinGameFrame();
            }
        });
        
        // Ajouter les boutons à la fenêtre
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 10, 10));
        panel.add(createGameButton);
        panel.add(joinGameButton);
        
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        
        // Rendre la fenêtre visible
        frame.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        frame.setVisible(true);
    }
}
