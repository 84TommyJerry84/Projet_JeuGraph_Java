package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * La classe CreateGameFrame représente une fenêtre permettant de créer une partie.
 * L'utilisateur peut y spécifier un numéro de port et choisir un niveau de 1 à 7.
 */
public class CreateGameFrame extends JFrame {
    private JTextField portField;
    private JButton createButton;
    private JButton[] levelButtons;
    private int selectedLevel = -1;

    /**
     * Constructeur de CreateGameFrame. Initialise et affiche la fenêtre.
     */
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
                dispose();
            }
        });
        
        // Centrer la fenêtre et la rendre visible
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Met à jour l'apparence des boutons de niveau en fonction du niveau sélectionné.
     */
    private void updateButtonAppearance() {
        for (int i = 0; i < levelButtons.length; i++) {
            if (i == selectedLevel) {
                levelButtons[i].setBackground(Color.lightGray); // Change la couleur de fond pour le bouton sélectionné
            } else {
                levelButtons[i].setBackground(null); // Réinitialise la couleur de fond pour les autres boutons
            }
        }
    }
    
    /**
     * Retourne l'index du niveau sélectionné.
     *
     * @return l'index du niveau sélectionné
     */
    private int getSelectedLevel() {
        return selectedLevel;
    }

    /**
     * Démarre le serveur en exécutant la commande correspondante dans un terminal.
     *
     * @param port le numéro de port à utiliser pour le serveur
     */
    private void startServer(String port) {
        try {
            String url = new java.io.File(CreateGameFrame.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
            String command = "cmd /c start cmd /k \"java -cp " + url + " Serveur.Serveur " + port;
            Runtime.getRuntime().exec(command);
        } catch (URISyntaxException | IOException ex) {
            Logger.getLogger(CreateGameFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Classe interne pour gérer les actions des boutons de niveau.
     */
    private class LevelButtonListener implements ActionListener {
        private int levelIndex;

        /**
         * Constructeur pour LevelButtonListener.
         *
         * @param levelIndex l'index du niveau associé à ce bouton
         */
        public LevelButtonListener(int levelIndex) {
            this.levelIndex = levelIndex;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            selectedLevel = levelIndex;
            updateButtonAppearance();
        }
    }
}
