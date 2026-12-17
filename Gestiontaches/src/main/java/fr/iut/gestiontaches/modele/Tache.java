package fr.iut.gestiontaches.modele;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Une tâche à effectuer.
 * <p>
 * La date de création est remplie automatiquement avec la date du jour
 * au moment où la tâche est créée, et ne peut plus être modifiée ensuite.
 * <p>
 * La classe implémente {@link Serializable} pour pouvoir être sauvegardée
 * dans un fichier. C'est pour cette raison que ses attributs sont de types
 * simples ({@code String}, {@code LocalDate}, énumérations) et non des
 * {@code StringProperty} JavaFX, qui ne sont pas sérialisables.
 * <p>
 * La classe est {@code final} (on ne peut pas en hériter) car son constructeur
 * appelle les setters pour valider les données.
 *
 * @author BRIAND
 */
public final class Tache implements Serializable {

    /** Numéro de version de la classe pour la sérialisation. */
    private static final long serialVersionUID = 1L;

    /** Type ou catégorie de la tâche. */
    private TypeTache type;

    /** Nom de la tâche. */
    private String nom;

    /** Description détaillée de la tâche qui peut être vide). */
    private String description;

    /** Date de création, fixée automatiquement à la création de l'objet. */
    private final LocalDate dateCreation;

    /** Date avant laquelle la tâche doit être effectuée. */
    private LocalDate dateLimite;

    /** Niveau d'importance de la tâche. */
    private Importance importance;

    /** Indique si la tâche a été effectuée. */
    private boolean terminee;

    /**
     * Crée une nouvelle tâche (non terminée.
     * La date de création est la date du jour.
     *
     * @param type        le type de la tâche
     * @param nom         le nom de la tâche (obligatoire, non vide)
     * @param description la description (une chaîne vide si {@code null})
     * @param dateLimite  la date limite de la tâche
     * @param importance  l'importance de la tâche
     * @throws IllegalArgumentException si le nom est vide ou si un paramètre
     *                                  obligatoire vaut {@code null}
     */
    public Tache(TypeTache type, String nom, String description,
                 LocalDate dateLimite, Importance importance) {
        this.dateCreation = LocalDate.now();
        this.terminee = false;
        
        setType(type);
        setNom(nom);
        setDescription(description);
        setDateLimite(dateLimite);
        setImportance(importance);
    }

    /**
     * Retourne le type de la tâche.
     *
     * @return le type
     */
    public TypeTache getType() {
        return type;
    }

    /**
     * Modifie le type de la tâche.
     *
     * @param type le nouveau type
     * @throws IllegalArgumentException si le type est {@code null}
     */
    public void setType(TypeTache type) {
        if (type == null) {
            throw new IllegalArgumentException("Le type de la tâche est obligatoire.");
        }
        this.type = type;
    }

    /**
     * Retourne le nom de la tâche.
     *
     * @return le nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifie le nom de la tâche.
     *
     * @param nom le nouveau nom (ne doit pas etre vide)
     * @throws IllegalArgumentException si le nom est {@code null} ou vide
     */
    public void setNom(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la tâche est obligatoire.");
        }
        this.nom = nom.trim(); //trim() pour éliminer les espaces pour éviter de faussé les calcul 
    }

    /**
     * Retourne la description de la tâche.
     *
     * @return la description (jamais {@code null})
     */
    public String getDescription() {
        return description;
    }

    /**
     * Modifie la description de la tâche.
     *
     * @param description la nouvelle description ; {@code null} est remplacé par une chaîne vide
     */
    public void setDescription(String description) {
        this.description = (description == null) ? "" : description.trim();
    }

    /**
     * Retourne la date de création de la tâche.
     *
     * @return la date de création
     */
    public LocalDate getDateCreation() {
        return dateCreation;
    }

    /**
     * Retourne la date limite de la tâche.
     *
     * @return la date limite
     */
    public LocalDate getDateLimite() {
        return dateLimite;
    }

    /**
     * Modifie la date limite de la tâche.
     *
     * @param dateLimite la nouvelle date limite
     * @throws IllegalArgumentException si la date est {@code null}
     */
    public void setDateLimite(LocalDate dateLimite) {
        if (dateLimite == null) {
            throw new IllegalArgumentException("La date limite est obligatoire.");
        }
        this.dateLimite = dateLimite;
    }

    /**
     * Retourne l'importance de la tâche.
     *
     * @return l'importance
     */
    public Importance getImportance() {
        return importance;
    }

    /**
     * Modifie l'importance de la tâche.
     *
     * @param importance la nouvelle importance
     * @throws IllegalArgumentException si l'importance est {@code null}
     */
    public void setImportance(Importance importance) {
        if (importance == null) {
            throw new IllegalArgumentException("L'importance de la tâche est obligatoire.");
        }
        this.importance = importance;
    }

    /**
     * Indique si la tâche a été effectuée.
     *
     * @return {@code true} si la tâche est terminée
     */
    public boolean isTerminee() {
        return terminee;
    }

    /**
     * Marque la tâche comme terminée ou non terminée.
     *
     * @param terminee {@code true} pour marquer la tâche comme effectuée
     */
    public void setTerminee(boolean terminee) {
        this.terminee = terminee;
    }

    /**
     * Indique si la tâche doit être effectuée aujourd'hui :
     * sa date limite est la date du jour et elle n'est pas terminée.
     *
     * @return {@code true} si la tâche est à faire aujourd'hui
     */
    public boolean estAFaireAujourdhui() {
        return !terminee && dateLimite.equals(LocalDate.now());
    }

    /**
     * Indique si la tâche est en retard :
     * sa date limite est dépassée et elle n'est pas terminée.
     *
     * @return {@code true} si la tâche est en retard
     */
    public boolean estEnRetard() {
        return !terminee && dateLimite.isBefore(LocalDate.now());
    }

    /**
     * Retourne une représentation textuelle courte de la tâche.
     *
     * @return le nom, le type et la date limite de la tâche
     */
    @Override
    public String toString() {
        return nom + " (" + type + ", à faire pour le " + dateLimite + ")";
    }
}