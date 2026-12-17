/**
 * Module de l'application de gestion de tâches.
 * <p>
 * Il utilise JavaFX ({@code javafx.controls}) pour l'interface graphique
 * et rend ses packages accessibles (notamment pour la documentation Javadoc).
 */
module fr.iut.gestiontaches {
    requires javafx.controls;

    exports fr.iut.gestiontaches;
    exports fr.iut.gestiontaches.modele;
    exports fr.iut.gestiontaches.persistance;
    exports fr.iut.gestiontaches.vue;
}