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
 * La classe JoinGameFrame représente une fenêtre permettant de rejoindre une partie.
 * L'utilisateur peut y spécifier un numéro de port et une adresse IP pour rejoindre une partie.
 */
public class JoinGameFrame extends JFrame {
    private JTextField portField;
    private JTextField ipField;
    private JButton joinButton;

    /**
     * Constructeur de JoinGameFrame. Initialise et affiche la fenêtre.
     */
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
                dispose();
                // Anciennement appelé ici
                //openGraphGameFrame(2, -1); // Utilisateur 2
            }
        });
        
        // Centrer la fenêtre et la rendre visible
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    /**
     * Démarre le client en exécutant la commande correspondante dans un terminal.
     *
     * @param ip l'adresse IP du serveur à rejoindre
     * @param port le numéro de port à utiliser pour la connexion au serveur
     */
    private void startClient(String ip, String port) {
        try {
            String url = new java.io.File(JoinGameFrame.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
            String command = "cmd /c start cmd /k \"java -cp " + url + " Client.Client " + ip + " " + port;
            Runtime.getRuntime().exec(command);
            
        } catch (URISyntaxException | IOException ex) {
            Logger.getLogger(CreateGameFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    
}
