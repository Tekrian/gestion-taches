package fr.iut.gestiontaches;

import fr.iut.gestiontaches.modele.GestionnaireTaches;
import fr.iut.gestiontaches.persistance.SauvegardeTaches;
import fr.iut.gestiontaches.vue.AlerteTachesDuJour;
import fr.iut.gestiontaches.vue.FenetrePrincipale;

import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Point d'entrée de l'application de gestion de tâches.
 * <p>
 * Au lancement, les tâches sauvegardées sont chargées dans le
 * {@link GestionnaireTaches}, puis la fenêtre principale s'affiche.
 *
 * @author BRIAND
 */
public class App extends Application {
    
    /**
     * Crée l'application. Le constructeur est appelé automatiquement
     * par JavaFX au lancement, avant la méthode {@link #start(Stage)}.
     */
    public App() {
    }

    /**
     * Méthode appelée automatiquement par JavaFX au lancement.
     *
     * @param stage la fenêtre principale fournie par JavaFX
     */
    @Override
    public void start(Stage stage) {
        GestionnaireTaches gestionnaire = GestionnaireTaches.getInstance();
        SauvegardeTaches sauvegarde = new SauvegardeTaches();

        chargerTaches(gestionnaire, sauvegarde);
        gestionnaire.setSauvegarde(sauvegarde);

        FenetrePrincipale fenetre = new FenetrePrincipale(stage);
        fenetre.afficher();
        // Affichage de l'alerte des tâches du jour après l'affichage de la fenêtre principale
        AlerteTachesDuJour.afficher(stage, gestionnaire.getTachesDuJour(), gestionnaire.getTachesEnRetard().size());
    }

    /**
     * Charge les tâches sauvegardées dans le gestionnaire.
     * En cas d'erreur, un message est affiché et l'application démarre sans tâche.
     *
     * @param gestionnaire le gestionnaire à remplir
     * @param sauvegarde   la sauvegarde à lire
     */
    private void chargerTaches(GestionnaireTaches gestionnaire, SauvegardeTaches sauvegarde) {
        try {
            gestionnaire.chargerTaches(sauvegarde.charger());
        } catch (IOException | ClassNotFoundException e) {
            Alert erreur = new Alert(Alert.AlertType.ERROR);
            erreur.setTitle("Erreur de chargement");
            erreur.setHeaderText("Impossible de lire les tâches sauvegardées.");
            erreur.setContentText("Fichier : " + sauvegarde.getFichier() + "\n" + e.getMessage());
            erreur.showAndWait();
        }
    }

    /**
     * Lance l'application JavaFX.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        launch(args);
    }
}