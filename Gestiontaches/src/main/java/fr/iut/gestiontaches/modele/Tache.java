/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.iut.gestiontaches.modele;

import java.time.LocalDate;

/**
 * Une tâche à effectuer.
 * @author BRIAND
 */
public class Tache {
    
    /** Type ou ctégorie de la tâche. */
    private TypeTache type;
    
    /** Nom de la tâche. */
    private String nom;
    
    /** Description détaillée d'une tâche (peut être vide). */
    private String description;
    
    /**Date de création de la tâche. */
    private final LocalDate dateCreation;
    
    /**Date avant laquelle la tâche doit être effectuée. */
    private LocalDate dateLimite;
    
    /** Niveau d'importance de la tâche. */
    private Importance importance;
    
    /**
     * Crée une nouvelle tâche. La date de création est la date du jour.
     *
     * @param type        le type de la tâche
     * @param nom         le nom de la tâche
     * @param description la description
     * @param dateLimite  la date limite de la tâche
     * @param importance  l'importance de la tâche
     */
    public Tache(TypeTache type, String nom, String description,
                 LocalDate dateLimite, Importance importance) {
        this.dateCreation = LocalDate.now();
        this.type = type;
        this.nom = nom;
        this.description = description;
        this.dateLimite = dateLimite;
        this.importance = importance;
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
     * Retourne le nom de la tâche.
     *
     * @return le nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne la description de la tâche.
     *
     * @return la description
     */
    public String getDescription() {
        return description;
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
     * Retourne l'importance de la tâche.
     *
     * @return l'importance
     */
    public Importance getImportance() {
        return importance;
    }
}
