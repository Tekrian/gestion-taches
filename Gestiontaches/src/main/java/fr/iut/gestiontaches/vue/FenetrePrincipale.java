/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.iut.gestiontaches.vue;

import fr.iut.gestiontaches.modele.GestionnaireTaches;
import fr.iut.gestiontaches.modele.Importance;
import fr.iut.gestiontaches.modele.Tache;
import fr.iut.gestiontaches.modele.TypeTache;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Fenêtre principale de l'application : affiche les tâches dans un tableau.
 *
 * @author BRIAND
 */
public class FenetrePrincipale {
    /** Format d'affichage des dates ("dd/MM/yyyy")*/
    public static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
     /** Largeur initiale de la fenêtre. */
    private static final int LARGEUR_FENETRE = 1000;

    /** Hauteur initiale de la fenêtre. */
    private static final int HAUTEUR_FENETRE = 600;

    /** La fenêtre JavaFX. */
    private final Stage stage;

    /** Le gestionnaire des tâches (Singleton). */
    private final GestionnaireTaches gestionnaire;
    
    /** Liste observable reliée au tableau : la modifier met à jour l'affichage. */
    private final ObservableList<Tache> donnees;

    /** Le tableau des tâches. */
    private final TableView<Tache> table;

    /**
     * Construit la fenêtre principale dans le {@link Stage} fourni par JavaFX.
     *
     * @param stage la fenêtre principale de l'application
     */
    public FenetrePrincipale(Stage stage) {
        this.stage = stage;
        this.gestionnaire = GestionnaireTaches.getInstance();

        donnees = FXCollections.observableArrayList();
        table = creerTable();

        Label titre = new Label("Mes tâches");
        titre.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        BorderPane racine = new BorderPane();
        racine.setTop(titre);
        racine.setCenter(table);
        racine.setPadding(new Insets(10));
        BorderPane.setMargin(titre, new Insets(0, 0, 10, 0));

        Scene scene = new Scene(racine, LARGEUR_FENETRE, HAUTEUR_FENETRE);
        stage.setTitle("Gestion de tâches");
        stage.setMinWidth(700);
        stage.setMinHeight(400);
        stage.setScene(scene);

        rafraichir();
    }
    
    /**
     * Affiche la fenêtre à l'écran.
     */
    public void afficher() {
        stage.show();
    }
    
    /**
     * Crée le tableau des tâches et ses colonnes.
     *
     * @return le tableau configuré
     */
    private TableView<Tache> creerTable() {
        // On crée le tableau pour lignes Tache
        TableView<Tache> tableau = new TableView<>();

        TableColumn<Tache, TypeTache> colonneType = new TableColumn<>("Type");
        // On utilise une SimpleObjectProperty parce que TypeTache n'est  pas de type Property
        colonneType.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getType()));

        TableColumn<Tache, String> colonneNom = new TableColumn<>("Nom");
        //convertir le nom (String) en propriété observable
        colonneNom.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNom()));

        TableColumn<Tache, LocalDate> colonneDateCreation = creerColonneDate("Créée le");
        colonneDateCreation.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDateCreation()));

        TableColumn<Tache, LocalDate> colonneDateLimite = creerColonneDate("Date limite");
        colonneDateLimite.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDateLimite()));

        TableColumn<Tache, Importance> colonneImportance = new TableColumn<>("Importance");
        colonneImportance.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getImportance()));

        TableColumn<Tache, String> colonneStatut = new TableColumn<>("Statut");
        colonneStatut.setCellValueFactory(c -> new SimpleStringProperty(statutDe(c.getValue())));

        TableColumn<Tache, String> colonneDescription = new TableColumn<>("Description");
        colonneDescription.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescription()));

        tableau.getColumns().add(colonneType);
        tableau.getColumns().add(colonneNom);
        tableau.getColumns().add(colonneDateCreation);
        tableau.getColumns().add(colonneDateLimite);
        tableau.getColumns().add(colonneImportance);
        tableau.getColumns().add(colonneStatut);
        tableau.getColumns().add(colonneDescription);

        // Responsive : les colonnes se partagent toute la largeur du tableau
        tableau.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tableau.setPlaceholder(new Label("Aucune tâche pour le moment."));

        tableau.setItems(donnees);
        return tableau;
    }
    
    /**
     * Crée une colonne qui affiche une date au format jj/mm/aaaa.
     *
     * @param titre le titre de la colonne
     * @return la colonne configurée
     */
    private TableColumn<Tache, LocalDate> creerColonneDate(String titre) {
        TableColumn<Tache, LocalDate> colonne = new TableColumn<>(titre);
        colonne.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDate date, boolean vide) {
                super.updateItem(date, vide);
                if (vide || date == null) {
                    setText(null);
                } else {
                    setText(date.format(FORMAT_DATE));
                }
            }
        });
        return colonne;
    }

    /**
     * Retourne le statut d'une tâche sous forme de texte.
     *
     * @param tache la tâche
     * @return "Terminée", "En retard", "Aujourd'hui" ou "À venir"
     */
    private String statutDe(Tache tache) {
        if (tache.isTerminee()) {
            return "Terminée";
        } else if (tache.estEnRetard()) {
            return "En retard";
        } else if (tache.estAFaireAujourdhui()) {
            return "Aujourd'hui";
        }
        return "À venir";
    }

    /**
     * Recharge les tâches du gestionnaire dans le tableau.
     */
    public void rafraichir() {
        donnees.setAll(gestionnaire.getTaches());
        table.refresh();
    }

}
