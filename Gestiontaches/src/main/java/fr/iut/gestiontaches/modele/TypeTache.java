/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package fr.iut.gestiontaches.modele;

/**
 * Les différents types ou catégories possibles pour une tâche.
 * <p>
 * Chaque valeur possède un libellé lisible, utilisé pour l'affichage
 * dans l'interface graphique.
 *
 * @author BRIAND
 */
public enum TypeTache {

    /** Tâche liée au travail ou à l'entreprise. */
    TRAVAIL("Travail"),
    /** Tâche liée aux études (cours, devoirs, projets). */
    ETUDES("Études"),
    /** Tâche de loisir. */
    LOISIR("Loisir"),
    /** Tâche personnelle (administratif, santé...). */
    PERSONNEL("Personnel"),
    /** Courses et achats. */
    COURSES("Courses"),
    /** Tout ce qui est différent des autres catégories. */
    AUTRE("Autre");

    /** Libellé affiché à l'utilisateur. */
    private final String libelle;

    /**
     * Construit une valeur de l'énumération avec son libellé.
     *
     * @param libelle le texte affiché à l'utilisateur
     */
    TypeTache(String libelle) {
        this.libelle = libelle;
    }

    /**
     * Retourne le libellé lisible du type.
     *
     * @return le libellé, par exemple "Travail"
     */
    public String getLibelle() {
        return libelle;
    }

    /**
     * Retourne le libellé : c'est ce texte que JavaFX affiche
     * dans les listes déroulantes et les tableaux.
     *
     * @return le libellé du type
     */
    @Override
    public String toString() {
        return libelle;
    }
}
