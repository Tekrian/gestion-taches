package fr.iut.gestiontaches.modele;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

/**
 * Niveau d'imporatnce d'une tâche
 * <p>
 * Les valeurs sont déclarées d e la moins importante à la plus importante:
 * l'ordre de déclaration sert aussi donc à trier les tâches par ordre d'importance.
 * @author BRIAND
 */
public enum Importance {
    /** Tâche peu importante. */
    FAIBLE("Faible"),
    /** Tâche d'importance moyenne. */
    MOYENNE("Moyenne"),
    /** Tâche importante. */
    HAUTE("Haute"),
    /** Tâche urgente. */
    CRITIQUE("Critique");
    
    /** Libellé à afficher à l'utilisateur. */
    private final String libelle;
    
    /**
     * Construit une valeur de l'énumération avec son libellé.
     * 
     * @param libelle le texte affiché à l'utilisateur
     */
    Importance(String libelle){
        this.libelle = libelle;
    }
    
    /**
     * Retourne le libellé de l'importance.
     * 
     * @return le libellé, par exemple "Haute"
     */
    public String getLibelle(){
        return libelle;
    }
    
    /**
     * Retourne le libellé, affiché par JavaFx dans les listes et tableaux.
     * @return le libellé de l'importance.
     */
    @Override
    public String toString(){
        return libelle;
    }
}
