package fr.iut.gestiontaches;

/**
 * Classe de lancement utilisée par le fichier JAR exécutable.
 * <p>
 * Un JAR qui contient JavaFX ne peut pas démarrer directement sur une classe
 * qui hérite de {@code Application} : on passe donc par cette classe
 * intermédiaire, qui appelle simplement {@link App#main(String[])}.
 *
 * @author BRIAND
 * @version 1.0
 */
public final class Lanceur {

    /** Constructeur privé de Lanceur. */
    private Lanceur() {
    }

    /**
     * Point d'entrée du JAR.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        App.main(args);
    }
}
