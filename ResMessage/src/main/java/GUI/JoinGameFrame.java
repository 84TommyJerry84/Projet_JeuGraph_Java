package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class JoinGameFrame extends JFrame {
    private JTextField portField;
    private JTextField ipField;
    private JButton joinButton;

    public JoinGameFrame() {
        setTitle("Rejoindre une Partie");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Créer les composants
        JLabel portLabel = new JLabel("Numéro de Port:");
        portField = new JTextField(10);
        
        JLabel ipLabel = new JLabel("Adresse IP:");
        ipField = new JTextField(15);
        
        joinButton = new JButton("Rejoindre");
        
        // Ajouter les composants au panneau
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(portLabel);
        panel.add(portField);
        panel.add(ipLabel);
        panel.add(ipField);
        panel.add(joinButton);
        
        // Ajouter le panneau au cadre
        getContentPane().add(panel, BorderLayout.CENTER);
        
        // Ajouter un écouteur d'événements pour le bouton Rejoindre
        joinButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String port = portField.getText();
                String ip = ipField.getText();
                startClient(ip, port);
                openGraphGameFrame(2, -1); // Utilisateur 2
            }
        });
        
        // Centrer la fenêtre et la rendre visible
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void openGraphGameFrame(int playerNumber, int level) {
        dispose(); // Ferme la fenêtre actuelle
        GraphGameFrame graphGameFrame = new GraphGameFrame(playerNumber); // Ouvre la fenêtre du jeu du graphe
    }
    
    private void startClient(String ip, String port) {
        String command = "cmd /k start java -cp ../../../../target/classes/ Client.Client " + ip + " " + port;
        try {
            Runtime.getRuntime().exec(command);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
