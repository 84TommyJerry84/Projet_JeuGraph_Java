/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interface_graphiquesae;

/**
 *
 * @author tommi
 */
public class Main {


public static void main(String[] args) {
    // Créez une instance de vos classes Accueil et Rejoindre
    Accueil accueil = new Accueil();
    Rejoindre rejoindre = new Rejoindre();

    // Créez une instance de votre AccueilController en passant les instances de Accueil et Rejoindre
    AccueilController accueilController = new AccueilController(accueil, rejoindre);

    // Affichez l'écran d'accueil
    accueil.setVisible(true);

}


}

    

