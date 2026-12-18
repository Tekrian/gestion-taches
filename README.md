# Gestion de tâches

Application de bureau en Java / JavaFX.
Projet réalisé dans le cadre de la ressource **R3.04 – Qualité de développement** (BUT Informatique, 2e année).
Choix du sujet : sujet 2, une application qui permet de gérer une liste de tâches à effectuer.

## Fonctionnalités
- Ajouter, modifier et supprimer une tâche
- Une tâche possède : type, nom, description, date de création (remplie automatiquement), date limite et importance
- Sauvegarde automatique des tâches après chaque action (modification, suppression, ajout).
- L'archivage des données est géré dans un fichier (la sérialisation).
- Au lancement, une boîte de dialogue affiche les tâches à effectuer le jour même

**En plus du sujet :** 
- statut de chaque tâche (À venir, Aujourd'hui, En retard, Terminée), 
- possibilité de marquer une tâche comme terminée, 
- une boite de confirmation avant suppression, 
- vérification de la saisie avec message d'erreur (pour les attributs qui ne doivent pas être null ou champs vide ), 
- tri par colonne.

## Lancer l'application
Avec le fichier JAR:
```
cd Gestiontaches
java -jar target/GestionTaches.jar
```
Ou avec NetBeans : ouvrir le dossier `Gestiontaches`, puis lancer le projet (avec F6).

## Organisation du code
| Package | Rôle |
|---|---|
| `fr.iut.gestiontaches` | démarrage de l'application (`App`, `Lanceur`) |
| `modele` | les données, mes classes de base  : `Tache`, `TypeTache`, `Importance`, `GestionnaireTaches` |
| `persistance` | la classe pour la sauvegarde dans un fichier : `SauvegardeTaches` |
| `vue` | les classes pour l'interface JavaFX : `FenetrePrincipale`, `FormulaireTache`, `AlerteTachesDuJour` |
La classe `DonneesDemo` dans le package `fr.iut.gestiontaches` est pour lre jeu de donées.

## Design pattern : Singleton
La fenêtre, le formulaire et le démarrage de l'application doivent tous travailler sur **la même liste de tâches**.
`GestionnaireTaches` applique donc le pattern **Singleton** : son constructeur est privé, et l'unique instance est obtenue par la méthode statique `getInstance()`. Il est ainsi impossible d'avoir deux listes différentes.

## Sauvegarde
Les tâches sont enregistrées dans le fichier `gestion-taches.dat`, dans le dossier personnel de l'utilisateur.
Le fichier est réécrit après chaque ajout, modification ou suppression.

## Documentation
La documentation Javadoc est disponible dans `docs/javadocs/index.html`.

## Technologies
Java 21, JavaFX 21, Maven, NetBeans

## Auteur
Briand Kokou TETEH