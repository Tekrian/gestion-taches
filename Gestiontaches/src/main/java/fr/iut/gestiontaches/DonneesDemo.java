package fr.iut.gestiontaches;

import fr.iut.gestiontaches.modele.Importance;
import fr.iut.gestiontaches.modele.Tache;
import fr.iut.gestiontaches.modele.TypeTache;
import fr.iut.gestiontaches.persistance.SauvegardeTaches;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Jeu de données de démonstration : remplit la liste avec des tâches variées.
 *
 * @author BRIAND
 */
public final class DonneesDemo {

    /** Constructeur privé : classe utilitaire, jamais instanciée. */
    private DonneesDemo() {
    }

    /**
     * Crée les tâches de démonstration et les écrit dans le fichier de sauvegarde.
     */
    public static void creer() {
        LocalDate aujourdhui = LocalDate.now();
        List<Tache> taches = new ArrayList<>();

        // À faire aujourd'hui
        taches.add(new Tache(TypeTache.ETUDES, "Soutenance du projet Java",
                "Présenter l'application de gestion de tâches", aujourdhui, Importance.CRITIQUE));
        taches.add(new Tache(TypeTache.COURSES, "Faire les courses",
                "Pain, lait, fruits", aujourdhui, Importance.MOYENNE));

        // En retard
        taches.add(new Tache(TypeTache.PERSONNEL, "Payer la facture internet",
                "Avant la coupure", aujourdhui.minusDays(2), Importance.HAUTE));
        taches.add(new Tache(TypeTache.TRAVAIL, "Envoyer le compte rendu",
                "Réunion de lundi", aujourdhui.minusDays(1), Importance.MOYENNE));

        // À venir
        taches.add(new Tache(TypeTache.LOISIR, "Cinéma avec des amis",
                "Séance de 20h", aujourdhui.plusDays(2), Importance.FAIBLE));
        taches.add(new Tache(TypeTache.TRAVAIL, "Réunion d'équipe",
                "Point hebdomadaire", aujourdhui.plusDays(3), Importance.MOYENNE));
        taches.add(new Tache(TypeTache.ETUDES, "Réviser le partiel de BDD",
                "Chapitres 1 à 5", aujourdhui.plusDays(7), Importance.HAUTE));
        taches.add(new Tache(TypeTache.AUTRE, "Prendre rendez-vous chez le dentiste",
                "", aujourdhui.plusDays(14), Importance.FAIBLE));

        // Terminées
        Tache sport = new Tache(TypeTache.LOISIR, "Séance de sport",
                "Salle de 18h", aujourdhui.minusDays(1), Importance.FAIBLE);
        sport.setTerminee(true);
        taches.add(sport);
        Tache inscription = new Tache(TypeTache.ETUDES, "Inscription aux examens",
                "Sur l'ENT", aujourdhui.plusDays(5), Importance.CRITIQUE);
        inscription.setTerminee(true);
        taches.add(inscription);

        try {
            new SauvegardeTaches().sauvegarder(taches);
            System.out.println("Jeu de démonstration créé : " + taches.size() + " tâches.");
        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}