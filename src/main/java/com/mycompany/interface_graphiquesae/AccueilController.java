package com.mycompany.interface_graphiquesae;

import com.mycompany.interface_graphiquesae.Accueil;
import com.mycompany.interface_graphiquesae.Rejoindre; // Assurez-vous d'importer la classe Rejoindre

public class AccueilController {
    private Accueil accueil;
    private Rejoindre rejoindre; // Ajoutez une instance de l'écran Rejoindre

    public AccueilController(Accueil accueil, Rejoindre rejoindre) {
        this.accueil = accueil;
        this.rejoindre = rejoindre;

        this.accueil.getLoginButton().addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = accueil.getUsernameField().getText();
        String password = accueil.getPasswordField().getText();

        // Insérez ici la logique de connexion
        // Par exemple, vérifiez si le nom d'utilisateur et le mot de passe sont valides.
        // Si oui, passez à l'écran suivant. Sinon, affichez un message d'erreur.

        if (username.equals("joueur1") && password.equals("mdp")) { // Remplacez ceci par votre propre logique de vérification
            accueil.setVisible(false); // Fermez l'écran Accueil
            rejoindre.setVisible(true); // Ouvrez l'écran Rejoindre
        } else {
            // Affichez un message d'erreur
            System.out.println(username);
            System.out.println(password);
            System.out.println("Erreur de connexion : nom d'utilisateur ou mot de passe incorrect.");
        }
    }
}