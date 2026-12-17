/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.iut.gestiontaches.vue;

import fr.iut.gestiontaches.modele.GestionnaireTaches;
import fr.iut.gestiontaches.modele.Importance;
import fr.iut.gestiontaches.modele.Tache;
import fr.iut.gestiontaches.modele.TypeTache;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.time.LocalDate;

/**
 * Fenêtre de saisie d'une tâche, utilisée à la fois pour l'ajout
 * et pour la modification.
 * <p>
 * Si la tâche reçue vaut {@code null}, le formulaire est vide et crée une
 * nouvelle tâche. Sinon, il est pré-rempli et modifie la tâche existante.
 * Dans les deux cas, le {@link GestionnaireTaches} sauvegarde ensuite les tâches.
 *
 * @author BRIAND
 * @version 1.0
 */
public class FormulaireTache {

    /** La fenêtre du formulaire. */
    private final Stage fenetre;

    /** La tâche modifiée, ou {@code null} pour une création. */
    private final Tache tacheAModifier;

    /** Champ du nom. */
    private final TextField champNom = new TextField();

    /** Zone de texte de la description. */
    private final TextArea champDescription = new TextArea();

    /** Liste déroulante des types. */
    private final ComboBox<TypeTache> choixType = new ComboBox<>();

    /** Liste déroulante des niveaux d'importance. */
    private final ComboBox<Importance> choixImportance = new ComboBox<>();

    /** Sélecteur de la date limite. */
    private final DatePicker choixDateLimite = new DatePicker();

    /** Message d'erreur affiché si la saisie est incorrecte. */
    private final Label labelErreur = new Label();

    /**
     * Construit le formulaire.
     *
     * @param proprietaire   la fenêtre parente (bloquée tant que le formulaire est ouvert)
     * @param tacheAModifier la tâche à modifier, ou {@code null} pour créer une nouvelle tâche
     */
    public FormulaireTache(Window proprietaire, Tache tacheAModifier) {
        this.tacheAModifier = tacheAModifier;

        fenetre = new Stage();
        fenetre.initOwner(proprietaire);
        fenetre.initModality(Modality.WINDOW_MODAL);
        fenetre.setTitle(tacheAModifier == null ? "Nouvelle tâche" : "Modifier la tâche");

        choixType.getItems().addAll(TypeTache.values());
        choixImportance.getItems().addAll(Importance.values());
        champDescription.setWrapText(true);
        champDescription.setPrefRowCount(4);
        champNom.setPromptText("Ex. : Réviser le chapitre 14");
        choixDateLimite.setEditable(false); // choix uniquement via le calendrier
        labelErreur.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        remplirChamps();

        BorderPane racine = new BorderPane();
        racine.setCenter(creerGrille());
        racine.setBottom(creerBoutons());
        racine.setPadding(new Insets(15));

        Scene scene = new Scene(racine, 480, 400);
        fenetre.setScene(scene);
        fenetre.setMinWidth(380);
        fenetre.setMinHeight(350);
    }

    /**
     * Affiche le formulaire et attend qu'il soit fermé.
     */
    public void afficher() {
        fenetre.showAndWait();
    }

    /**
     * Pré-remplit les champs : avec les valeurs de la tâche à modifier,
     * ou avec des valeurs par défaut pour une nouvelle tâche.
     */
    private void remplirChamps() {
        if (tacheAModifier == null) {
            choixType.setValue(TypeTache.TRAVAIL);
            choixImportance.setValue(Importance.MOYENNE);
            choixDateLimite.setValue(LocalDate.now());
        } else {
            champNom.setText(tacheAModifier.getNom());
            champDescription.setText(tacheAModifier.getDescription());
            choixType.setValue(tacheAModifier.getType());
            choixImportance.setValue(tacheAModifier.getImportance());
            choixDateLimite.setValue(tacheAModifier.getDateLimite());
        }
    }

    /**
     * Crée la grille contenant les libellés et les champs de saisie.
     *
     * @return la grille du formulaire
     */
    private GridPane creerGrille() {
        GridPane grille = new GridPane();
        grille.setHgap(10);
        grille.setVgap(10);

        // Colonne 0 : libellés (taille fixe) ; colonne 1 : champs (s'élargissent)
        ColumnConstraints colonneLibelles = new ColumnConstraints();
        colonneLibelles.setMinWidth(Region.USE_PREF_SIZE); // les libellés ne sont jamais tronqués
        ColumnConstraints colonneChamps = new ColumnConstraints();
        colonneChamps.setHgrow(Priority.ALWAYS);
        grille.getColumnConstraints().addAll(colonneLibelles, colonneChamps);

        choixType.setMaxWidth(Double.MAX_VALUE);
        choixImportance.setMaxWidth(Double.MAX_VALUE);
        choixDateLimite.setMaxWidth(Double.MAX_VALUE);

        int ligne = 0;
        grille.addRow(ligne++, new Label("Nom * :"), champNom);
        grille.addRow(ligne++, new Label("Type :"), choixType);
        grille.addRow(ligne++, new Label("Importance :"), choixImportance);
        grille.addRow(ligne++, new Label("Date limite * :"), choixDateLimite);

        LocalDate dateCreation = (tacheAModifier == null) ? LocalDate.now() : tacheAModifier.getDateCreation();
        grille.addRow(ligne++, new Label("Créée le :"),
                new Label(dateCreation.format(FenetrePrincipale.FORMAT_DATE)));

        Label labelDescription = new Label("Description :");
        GridPane.setValignment(labelDescription, VPos.TOP);
        grille.addRow(ligne, labelDescription, champDescription);
        GridPane.setVgrow(champDescription, Priority.ALWAYS); // la description prend la hauteur restante
        ligne++;

        grille.add(labelErreur, 0, ligne, 2, 1);
        return grille;
    }

    /**
     * Crée la barre des boutons Enregistrer et Annuler.
     *
     * @return la barre de boutons
     */
    private HBox creerBoutons() {
        Button boutonEnregistrer = new Button("Enregistrer");
        Button boutonAnnuler = new Button("Annuler");
        boutonEnregistrer.setDefaultButton(true); // touche Entrée
        boutonAnnuler.setCancelButton(true);      // touche Échap

        boutonEnregistrer.setOnAction(e -> enregistrer());
        boutonAnnuler.setOnAction(e -> fenetre.close());

        HBox barre = new HBox(10, boutonAnnuler, boutonEnregistrer);
        barre.setAlignment(Pos.CENTER_RIGHT);
        barre.setPadding(new Insets(15, 0, 0, 0));
        return barre;
    }

    /**
     * Vérifie la saisie de l'utilisateur.
     *
     * @return un message d'erreur, ou {@code null} si la saisie est correcte
     */
    private String verifierSaisie() {
        if (champNom.getText() == null || champNom.getText().isBlank()) {
            return "Le nom de la tâche est obligatoire.";
        }
        if (choixDateLimite.getValue() == null) {
            return "La date limite est obligatoire.";
        }
        boolean dateModifiee = tacheAModifier == null
                || !choixDateLimite.getValue().equals(tacheAModifier.getDateLimite());
        if (dateModifiee && choixDateLimite.getValue().isBefore(LocalDate.now())) {
            return "La date limite ne peut pas être dans le passé.";
        }
        return null;
    }

    /**
     * Vérifie la saisie puis crée ou modifie la tâche, et ferme le formulaire.
     * En cas d'erreur, le message est affiché et le formulaire reste ouvert.
     */
    private void enregistrer() {
        String erreur = verifierSaisie();
        if (erreur != null) {
            labelErreur.setText(erreur);
            return;
        }

        GestionnaireTaches gestionnaire = GestionnaireTaches.getInstance();
        if (tacheAModifier == null) {
            Tache nouvelle = new Tache(choixType.getValue(), champNom.getText(),
                    champDescription.getText(),
                    choixDateLimite.getValue(), choixImportance.getValue());
            gestionnaire.ajouter(nouvelle);
        } else {
            tacheAModifier.setNom(champNom.getText());
            tacheAModifier.setDescription(champDescription.getText());
            tacheAModifier.setType(choixType.getValue());
            tacheAModifier.setImportance(choixImportance.getValue());
            tacheAModifier.setDateLimite(choixDateLimite.getValue());
            gestionnaire.modifier(tacheAModifier);
        }
        fenetre.close();
    }
}