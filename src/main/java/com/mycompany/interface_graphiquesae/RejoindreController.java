package com.mycompany.interface_graphiquesae;

public class RejoindreController {
    private Rejoindre view;

    public RejoindreController(Rejoindre view) {
        this.view = view;
        this.initController();
    }

    private void initController() {
        view.getJButton1().addActionListener(e -> joinGame());
    }

    private void joinGame() {
        // Instancie rejoindre
        Jeu nouvelleFenetre = new Jeu();

        // Rendez la nouvelle fenêtre visible et masquez la fenêtre d'accueil
        nouvelleFenetre.setVisible(true);
        view.dispose();
        view.setVisible(false);
    }
}
