/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.iut.gestiontaches.vue;

import fr.iut.gestiontaches.modele.Tache;

import javafx.scene.control.Alert;
import javafx.stage.Window;

import java.time.LocalDate;
import java.util.List;

/**
 * Boîte de dialogue affichée au lancement de l'application,
 * qui liste les tâches à effectuer le jour même.
 *
 * @author BRIAND
 * @version 1.0
 */
public final class AlerteTachesDuJour {

    /**
     * Constructeur privé : cette classe ne contient que des méthodes statiques,
     * on n'a donc jamais besoin de créer d'objet.
     */
    private AlerteTachesDuJour() {
    }

    /**
     * Affiche la boîte de dialogue des tâches du jour et attend qu'elle soit fermée.
     *
     * @param proprietaire la fenêtre principale
     * @param tachesDuJour les tâches à effectuer aujourd'hui
     */
    public static void afficher(Window proprietaire, List<Tache> tachesDuJour) {
        Alert alerte = new Alert(Alert.AlertType.INFORMATION);
        alerte.initOwner(proprietaire);
        alerte.setTitle("Tâches du jour");
        alerte.setHeaderText("Aujourd'hui, " + LocalDate.now().format(FenetrePrincipale.FORMAT_DATE)
                + " : " + tachesDuJour.size() + " tâche(s) à effectuer");
        alerte.showAndWait();
    }
}