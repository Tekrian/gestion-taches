package fr.iut.gestiontaches;

import fr.iut.gestiontaches.modele.GestionnaireTaches;
import fr.iut.gestiontaches.modele.Importance;
import fr.iut.gestiontaches.modele.Tache;
import fr.iut.gestiontaches.modele.TypeTache;
import fr.iut.gestiontaches.persistance.SauvegardeTaches;
import java.io.IOException;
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
        // ===== TEST TEMPORAIRE : sauvegarde =====
    SauvegardeTaches sauvegarde = new SauvegardeTaches();
    GestionnaireTaches g = GestionnaireTaches.getInstance();
    g.setSauvegarde(sauvegarde);

    g.ajouter(new Tache(TypeTache.ETUDES, "Rendre le projet Java", "JAR + Javadoc",
                        LocalDate.now(), Importance.CRITIQUE));
    System.out.println("Fichier : " + sauvegarde.getFichier());
    System.out.println("Existe ? " + sauvegarde.getFichier().exists());          // true

    // On simule un redémarrage : on relit le fichier
    try {
        System.out.println("Relu depuis le fichier : " + sauvegarde.charger());
    } catch (IOException | ClassNotFoundException e) {
        System.out.println("Erreur de lecture : " + e.getMessage());
    }
    // =========================================
    
    launch();
}

}