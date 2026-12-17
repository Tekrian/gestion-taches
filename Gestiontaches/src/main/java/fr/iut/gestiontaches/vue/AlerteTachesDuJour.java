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
     * @param nbEnRetard   le nombre de tâches en retard (signalé en plus
     */
    public static void afficher(Window proprietaire, List<Tache> tachesDuJour, int nbEnRetard) {
        Alert alerte = new Alert(Alert.AlertType.INFORMATION);
        alerte.initOwner(proprietaire);
        alerte.setTitle("Tâches du jour");
        alerte.setHeaderText("Aujourd'hui, " + LocalDate.now().format(FenetrePrincipale.FORMAT_DATE)
                + " : " + tachesDuJour.size() + " tâche(s) à effectuer");
        alerte.setContentText(construireMessage(tachesDuJour, nbEnRetard));
        alerte.setResizable(true);
        alerte.showAndWait();
    }
    
        /**
     * Construit le texte de la boîte de dialogue.
     *
     * @param tachesDuJour les tâches à effectuer aujourd'hui
     * @param nbEnRetard   le nombre de tâches en retard
     * @return le message à afficher
     */
    private static String construireMessage(List<Tache> tachesDuJour, int nbEnRetard) {
        StringBuilder message = new StringBuilder();
        if (tachesDuJour.isEmpty()) {
            message.append("Aucune tâche n'est prévue pour aujourd'hui.");
        } else {
            for (Tache t : tachesDuJour) {
                message.append("- ").append(t.getNom())
                        .append(" (").append(t.getType())
                        .append(", importance ").append(t.getImportance().getLibelle().toLowerCase())
                        .append(")\n");
            }
        }
        if (nbEnRetard > 0) {
            message.append("\nAttention : ").append(nbEnRetard).append(" tâche(s) en retard.");
        }
        return message.toString();
    }
}