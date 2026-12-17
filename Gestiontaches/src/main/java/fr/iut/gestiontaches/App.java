package fr.iut.gestiontaches;

import fr.iut.gestiontaches.modele.GestionnaireTaches;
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
    //TEST TEMPORAIRE : GestionnaireTaches (Singleton)
    GestionnaireTaches g1 = GestionnaireTaches.getInstance();
    GestionnaireTaches g2 = GestionnaireTaches.getInstance();
    System.out.println("Même objet ? " + (g1 == g2)); // qui doit donner true si bien 

    Tache a = new Tache(TypeTache.ETUDES, "Réviser", "", LocalDate.now(), Importance.HAUTE);
    Tache b = new Tache(TypeTache.LOISIR, "Cinéma", "", LocalDate.now().plusDays(3), Importance.FAIBLE);
    g1.ajouter(a);
    g1.ajouter(b);
    System.out.println("Tâches vues par g2 : " + g2.getTaches().size());  // 2
    System.out.println("Tâches du jour : " + g2.getTachesDuJour());         // Réviser

    g2.supprimer(b);
    System.out.println("Après suppression, vues par g1 : " + g1.getTaches().size());  // 1
    
    launch();
}

}