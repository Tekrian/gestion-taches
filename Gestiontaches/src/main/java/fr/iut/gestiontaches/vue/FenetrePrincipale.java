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
import java.util.Optional;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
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

    /** Bouton pour marquer la tâche sélectionnée comme terminée ou à faire. */
    private final Button boutonTerminer;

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
        boutonTerminer = new Button("Marquer terminée");

        Label titre = new Label("Mes tâches");
        titre.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        BorderPane racine = new BorderPane();
        racine.setTop(titre);
        racine.setCenter(table);
        racine.setBottom(creerBarreBoutons());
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
     * Crée la barre de boutons en bas de la fenêtre.
     * Les boutons qui agissent sur une tâche sont grisés tant qu'aucune
     * ligne n'est sélectionnée.
     *
     * @return la barre de boutons
     */
    private HBox creerBarreBoutons() {
        Button boutonAjouter = new Button("Ajouter");
        Button boutonModifier = new Button("Modifier");
        Button boutonSupprimer = new Button("Supprimer");

        // les actions des buttons
        boutonAjouter.setOnAction(e -> ouvrirFormulaire(null));
        boutonModifier.setOnAction(e -> ouvrirFormulaire(tacheSelectionnee()));
        boutonSupprimer.setOnAction(e -> supprimerTacheSelectionnee());
        boutonTerminer.setOnAction(e -> basculerTerminee());

        // Grisés tant qu'aucune ligne n'est sélectionnée
        boutonModifier.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        boutonSupprimer.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        boutonTerminer.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());

        // Le texte du bouton Terminer change selon la tâche sélectionnée
        table.getSelectionModel().selectedItemProperty()
                .addListener((obs, ancienne, nouvelle) -> mettreAJourBoutonTerminer());

        HBox barre = new HBox(10, boutonAjouter, boutonModifier, boutonSupprimer, boutonTerminer);
        barre.setPadding(new Insets(10, 0, 0, 0));

        //responsive : les bouttons dans barre
        for (Button b : new Button[]{boutonAjouter, boutonModifier, boutonSupprimer, boutonTerminer}) {
            b.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(b, Priority.ALWAYS);
        }
        return barre;
    }

    /**
     * Retourne la tâche sélectionnée dans le tableau.
     *
     * @return la tâche sélectionnée, ou {@code null} si aucune
     */
    private Tache tacheSelectionnee() {
        return table.getSelectionModel().getSelectedItem();
    }

    /**
     * Ouvre le formulaire d'ajout (si {@code tache} vaut {@code null})
     * ou de modification d'une tâche, puis rafraîchit le tableau.
     *
     * @param tache la tâche à modifier, ou {@code null} pour en créer une nouvelle
     */
    private void ouvrirFormulaire(Tache tache) {
        FormulaireTache formulaire = new FormulaireTache(stage, tache);
        formulaire.afficher();   // attend que le formulaire soit fermé
        rafraichir();
    }

    /**
     * Demande confirmation puis supprime la tâche sélectionnée.
     */
    private void supprimerTacheSelectionnee() {
        Tache tache = tacheSelectionnee();
        if (tache == null) {
            return;
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.initOwner(stage);
        confirmation.setTitle("Supprimer une tâche");
        confirmation.setHeaderText("Supprimer la tâche « " + tache.getNom() + " » ?");
        confirmation.setContentText("Cette action est définitive.");

        Optional<ButtonType> reponse = confirmation.showAndWait();
        if (reponse.isPresent() && reponse.get() == ButtonType.OK) {
            gestionnaire.supprimer(tache);
            rafraichir();
        }
    }

    /**
     * Marque la tâche sélectionnée comme terminée, ou de nouveau à faire.
     */
    private void basculerTerminee() {
        Tache tache = tacheSelectionnee();
        if (tache != null) {
            tache.setTerminee(!tache.isTerminee());
            gestionnaire.modifier(tache);
            rafraichir();
        }
    }

    /**
     * Met à jour le texte du bouton Terminer selon la tâche sélectionnée.
     */
    private void mettreAJourBoutonTerminer() {
        Tache tache = tacheSelectionnee();
        if (tache != null && tache.isTerminee()) {
            boutonTerminer.setText("Marquer à faire");
        } else {
            boutonTerminer.setText("Marquer terminée");
        }
    }

    /**
     * Recharge les tâches du gestionnaire dans le tableau.
     */
    public void rafraichir() {
        donnees.setAll(gestionnaire.getTaches());
        table.refresh();
        mettreAJourBoutonTerminer();
    }

}
