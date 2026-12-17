/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package fr.iut.gestiontaches.persistance;

import fr.iut.gestiontaches.modele.Tache;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Sauvegarde et chargement des tâches dans un fichier, par sérialisation.
 * <p>
 * Après chaque changement,le gestionnaire de tâches appelle {@link #sauvegarder(List)}
 * l'utilisateur n'a donc jamais besoin de cliquer sur Enregistrer .
 *
 * @author BRIAND
 */
public class SauvegardeTaches {

    /** Nom du fichier de sauvegarde par défaut. */
    public static final String NOM_FICHIER_DEFAUT = "gestion-taches.dat";

    /** Le fichier dans lequel les tâches sont sauvegardées. */
    private final File fichier;

    /**
     * Crée une sauvegarde utilisant le fichier par défaut,
     * placé dans le dossier personnel de l'utilisateur.
     */
    public SauvegardeTaches() {
        this(new File(System.getProperty("user.home"), NOM_FICHIER_DEFAUT));
    }

    /**
     * Crée une sauvegarde utilisant le fichier indiqué.
     *
     * @param fichier le fichier de sauvegarde
     */
    public SauvegardeTaches(File fichier) {
        this.fichier = fichier;
    }

    /**
     * Retourne le fichier utilisé pour la sauvegarde.
     *
     * @return le fichier de sauvegarde
     */
    public File getFichier() {
        return fichier;
    }

    /**
     * Écrit la liste des tâches dans le fichier.
     * Le contenu précédent du fichier est remplacé.
     *
     * @param taches les tâches à sauvegarder
     * @throws IOException en cas d'erreur d'écriture
     */
    public void sauvegarder(List<Tache> taches) throws IOException {
    ObjectOutputStream sortie = new ObjectOutputStream(new FileOutputStream(fichier));
    try {
        sortie.writeObject(new ArrayList<>(taches));
    } finally {
        sortie.close();
    }
}

    /**
     * Lit la liste des tâches depuis le fichier (désérialisation).
     * Si le fichier n'existe pas encore (premier lancement), retourne une liste vide.
     *
     * @return la liste des tâches lues
     * @throws IOException            en cas d'erreur de lecture
     * @throws ClassNotFoundException si le contenu du fichier ne correspond pas aux classes du programme
     */
    public List<Tache> charger() throws IOException, ClassNotFoundException {
    if (!fichier.exists()) {
        return new ArrayList<>();
    }
    ObjectInputStream entree = new ObjectInputStream(new FileInputStream(fichier));
    List<Tache> taches = (List<Tache>) entree.readObject();
    entree.close();
    return taches;
}
}