package com.mycompany.interface_graphiquesae;
import com.mycompany.interface_graphiquesae.Graphe;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class GraphPanel extends JPanel {
    private Graphe graphe;

    public GraphPanel(Graphe graphe) {
        this.graphe = graphe;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Calculer la largeur et la hauteur de la zone de dessin
        int width = getWidth();
        int height = getHeight();

        // Dessiner les arêtes
        for (int i = 0; i < graphe.nombreDeSommets; i++) {
            int x1 = width * (i + 1) / (graphe.nombreDeSommets + 1);
            for (Integer voisin : graphe.adj[i]) {
                int x2 = width * (voisin + 1) / (graphe.nombreDeSommets + 1);
                int y1 = height / 2; // Hauteur centrée
                int y2 = height / 2; // Hauteur centrée
                g.drawLine(x1, y1, x2, y2);
            }
        }

        // Dessiner les nœuds
        for (int i = 0; i < graphe.nombreDeSommets; i++) {
            int x = width * (i + 1) / (graphe.nombreDeSommets + 1);
            int y = height / 2; // Hauteur centrée
            g.fillOval(x - 5, y - 5, 10, 10); // Dessiner un cercle pour le nœud
        }
    }
}

