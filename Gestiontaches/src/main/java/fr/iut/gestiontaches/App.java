package fr.iut.gestiontaches;

import fr.iut.gestiontaches.modele.Importance;
import fr.iut.gestiontaches.modele.Tache;
import fr.iut.gestiontaches.modele.TypeTache;
import java.time.LocalDate;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();

        var label = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        var scene = new Scene(new StackPane(label), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
    // TEST TEMPORAIRE de la classe Tache
    Tache t = new Tache(TypeTache.ETUDES,"Réviser", "Chapitre 14"
                       , LocalDate.now().plusDays(2),  Importance.HAUTE);
    System.out.println("Nom          : " + t.getNom());
    System.out.println("Description  : " + t.getDescription());
    System.out.println("Type         : " + t.getType());
    System.out.println("Importance   : " + t.getImportance());
    System.out.println("Créée le     : " + t.getDateCreation());
    System.out.println("Date limite  : " + t.getDateLimite());
    
    
    //tâches du jour
    System.out.println("À faire aujourd'hui ? " + t.estAFaireAujourdhui());
    t.setDateLimite(LocalDate.now());
    System.out.println("Après changement de date : " + t.estAFaireAujourdhui());
    t.setTerminee(true);
    System.out.println("Une fois terminée : " + t.estAFaireAujourdhui());

    // la vérification pour une tâche sans nom
    try {
        Tache tache = new Tache(TypeTache.LOISIR, "", "desc", LocalDate.now(), Importance.FAIBLE);
        System.out.println("ERREUR : la tâche sans nom a été acceptée !");
    } catch (IllegalArgumentException e) {
        System.out.println("Refusée comme prévu : " + e.getMessage());
    }
    launch();
}

}