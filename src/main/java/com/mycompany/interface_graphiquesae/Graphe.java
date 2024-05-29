package com.mycompany.interface_graphiquesae;

import java.util.*;

public class Graphe {
    public int nombreDeSommets;
    public LinkedList<Integer> adj[];

    // Constructeur
    Graphe(int v) {
        nombreDeSommets = v;
        adj = new LinkedList[v];
        for (int i=0; i<v; ++i)
            adj[i] = new LinkedList();
    }

    // Méthode pour ajouter une arête au graphe
    void ajouterArete(int v,int w) {
        adj[v].add(w);
    }
}
