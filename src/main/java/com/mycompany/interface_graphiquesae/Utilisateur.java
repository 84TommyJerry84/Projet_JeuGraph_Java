package com.mycompany.interface_graphiquesae;

public class Utilisateur {
    private String login;
    private String motDePasse;

    // Constructeur
    public Utilisateur(String login, String motDePasse) {
        this.login = login;
        this.motDePasse = motDePasse;
    }

    // Méthodes pour accéder aux données (getters)
    public String getLogin() {
        return login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    // Méthodes pour modifier les données (setters)
    public void setLogin(String login) {
        this.login = login;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    // Autres méthodes utiles peuvent être ajoutées ici, comme la validation du mot de passe, etc.
}

