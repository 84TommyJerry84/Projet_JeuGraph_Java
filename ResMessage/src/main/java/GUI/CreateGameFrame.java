package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class CreateGameFrame extends JFrame {
    private JTextField portField;
    private JButton createButton;
    private JButton[] levelButtons;

    public CreateGameFrame() {
        setTitle("Créer une Partie");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Créer les composants
        JLabel portLabel = new JLabel("Numéro de Port:");
        portField = new JTextField(10);
        
        JLabel levelLabel = new JLabel("Choix du Niveau:");
        
        JPanel levelPanel = new JPanel(new GridLayout(1, 7, 5, 5));
        levelButtons = new JButton[7];
        for (int i = 0; i < 7; i++) {
            JButton levelButton = new JButton(Integer.toString(i + 1));
            levelButton.addActionListener(new LevelButtonListener(i));
            levelButtons[i] = levelButton;
            levelPanel.add(levelButton);
        }
        
        createButton = new JButton("Créer");
        
        // Ajouter les composants au panneau
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.add(portLabel);
        panel.add(portField);
        panel.add(levelLabel);
        panel.add(levelPanel);
        panel.add(createButton);
        
        // Ajouter le panneau au cadre
        getContentPane().add(panel, BorderLayout.CENTER);
        
        // Ajouter un écouteur d'événements pour le bouton Créer
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String port = portField.getText();
                int level = getSelectedLevel() + 1;
                startServer(port);
                openGraphGameFrame(1, level);
            }
        });
        
        // Centrer la fenêtre et la rendre visible
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private int selectedLevel = -1;

    private class LevelButtonListener implements ActionListener {
        private int levelIndex;

        public LevelButtonListener(int levelIndex) {
            this.levelIndex = levelIndex;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            selectedLevel = levelIndex;
            updateButtonAppearance();
        }
    }
    
    private void updateButtonAppearance() {
        for (int i = 0; i < levelButtons.length; i++) {
            if (i == selectedLevel) {
                levelButtons[i].setBackground(Color.lightGray); // Change la couleur de fond pour le bouton sélectionné
            } else {
                levelButtons[i].setBackground(null); // Réinitialise la couleur de fond pour les autres boutons
            }
        }
    }
    
    private int getSelectedLevel() {
        return selectedLevel;
    }
    
    private void startServer(String port) {
        // Chemin pas beau mais ça marche
        String command = "cmd /k start java -cp ../../../../target/classes/ Serveur.Serveur " + port;
        try {
            Runtime.getRuntime().exec(command);
        } catch (IOException e) {
            e.printStackTrace();    
        }
    }
    
    private void openGraphGameFrame(int playerNumber, int level) {
        dispose(); // Ferme la fenêtre actuelle
        GraphGameFrame graphGameFrame = new GraphGameFrame(playerNumber); // Ouvre la fenêtre du jeu du graphe
    }
}
