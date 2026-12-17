/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.iut.gestiontaches.modele;
import fr.iut.gestiontaches.persistance.SauvegardeTaches;

import java.io.IOException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gère la liste de toutes les tâches.
 * <p>
 * Cette classe applique le design pattern <b>Singleton</b>. Il n'existe
 * qu'un seul gestionnaire dans l'application, obtenue par {@link #getInstance()}. 
 * Donc la fenêtre principale, le formulaire travaillent tous sur la même liste de tâches.
 * 
 * @author BRIAND
 */
public class GestionnaireTaches {
    
    /** L'unique instance du gestionnaire (pattern Singleton). */
    private static GestionnaireTaches instance;
    
    /** La liste des tâches. */
    private final List<Tache> taches;
    /** La sauvegarde utilisée après chaque changement ({@code null} = pas de sauvegarde). */
    private SauvegardeTaches sauvegarde;
    
    /**
     * Constructeur privé : ne peut pas être appelé depuis une autre classe.
     * Il faut passer par {@link #getInstance()}.
     */
    private GestionnaireTaches(){
        taches = new ArrayList<>();
    }
    
    /**
     * Retourne l'unique instance du gestionnaire
     * @return le gestionnaire de tâches de l'application
     */
    public static GestionnaireTaches getInstance(){
        if(instance == null){
            instance = new GestionnaireTaches();
        }
        return instance;
    }
    
    
    /**
     * Ajoute une tache à la liste.
     * 
     * @param tache la tâche à ajouter
     * @throws IllegalArgumentException si la tâche est {@code null}
     */
    public void ajouter(Tache tache){
        if(tache == null){
            throw new IllegalArgumentException("Impossible d'ajouter une tâche nulle");
        }
        taches.add(tache);
        enregistrer();
    }   
    
    /**
     * Signale qu'une tâche existante a été modifiée
     * 
     * @param tache la ta^che qui a été modifiée
     * @throws IllegalArgumentException si la tâche n'est pas dans le gestionnaire
     */
    public void modifier(Tache tache){
        if(!taches.contains(tache)){
            throw new IllegalArgumentException("Cette tâche n'existe pas dans la liste.");
        }
        enregistrer();
    }
    
    /**
     * Supprime une tâche de la liste.
     *
     * @param tache la tâche à supprimer
     * @return {@code true} si la tâche a été trouvée et supprimée
     */
    public boolean supprimer(Tache tache) {
        boolean supprimee = taches.remove(tache);
        if (supprimee) {
            enregistrer();
        }
        return supprimee;
    }
    
    /**
     * Retourne toutes les tâches.
     * 
     * @return la liste non modifiable des tâches
     */
    public List<Tache> getTaches() {
        return Collections.unmodifiableList(taches);
    }
    
    /**
     * Retourne les tâches non terminées dont la date limite est aujourd'hui.
     *
     * @return la liste des tâches à faire aujourd'hui (éventuellement vide)
     */
    public List<Tache> getTachesDuJour() {
        List<Tache> resultat = new ArrayList<>();
        for (Tache t : taches) {
            if (t.estAFaireAujourdhui()) {
                resultat.add(t);
            }
        }
        return resultat;
    }

    /**
     * Retourne les tâches non terminées dont la date limite est dépassée.
     *
     * @return la liste des tâches en retard (éventuellement vide)
     */
    public List<Tache> getTachesEnRetard() {
        List<Tache> resultat = new ArrayList<>();
        for (Tache t : taches) {
            if (t.estEnRetard()) {
                resultat.add(t);
            }
        }
        return resultat;
    }
    
     /**
     * Remplace toutes les tâches par celles fournies
     * (utilisé au démarrage, avec les tâches lues dans le fichier).
     *
     * @param nouvellesTaches les tâches chargées
     */
    public void chargerTaches(List<Tache> nouvellesTaches) {
        taches.clear();
        taches.addAll(nouvellesTaches);
    }

    /**
     * Vide la liste des tâches.
     * Utilisé par les tests unitaires pour repartir d'un état propre.
     */
    public void reinitialiser() {
        taches.clear();
        sauvegarde = null;
    }
    
    /**
    * Définit la sauvegarde à utiliser après chaque changement.
    *
    * @param sauvegarde la sauvegarde, ou {@code null} pour ne rien sauvegarder
    */
    public void setSauvegarde(SauvegardeTaches sauvegarde) {
        this.sauvegarde = sauvegarde;
    }

    /**
     * Sauvegarde toutes les tâches dans le fichier, si une sauvegarde est définie.
     * Appelée après chaque ajout, modification ou suppression.
     */
    private void enregistrer() {
        if (sauvegarde == null) {
            return;
        }
        try {
            sauvegarde.sauvegarder(taches);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde des tâches : " + e.getMessage());
        }
    }
    
}
