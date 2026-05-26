package com.formation;

// ========== IMPORTATIONS ==========

// Imports pour gérer les fichiers
import java.io.File;
//      ↑ Classe pour représenter un fichier ou dossier sur le disque

import java.net.URL;
//      ↑ Classe pour représenter une adresse web/fichier (URL)

import java.net.URLClassLoader;
//      ↑ Chargeur de classe personnalisé (charge des JARs dynamiquement)

// Imports pour les chemins de fichiers
import java.nio.file.Paths;
//      ↑ Classe utilitaire pour construire des chemins de fichiers

// Imports pour les listes
import java.util.ArrayList;
//      ↑ Liste dynamique

import java.util.List;
//      ↑ Interface List

/**
 * Classe AppLauncher - Lanceur d'application avec gestion personnalisée des JAR
 *
 * Responsabilité : Charger TOUTES les dépendances (JavaFX + MySQL) AVANT de lancer MainApp
 *
 * Problème résolu :
 * ⚠️ JavaFX ne se charge pas automatiquement depuis Maven
 * → Solution : Charger manuellement tous les JARs dans un URLClassLoader
 *
 * Schéma :
 * AppLauncher.main()
 *   ↓
 * 1. Récupérer le dossier .m2/repository (cache Maven)
 * 2. Chercher tous les JARs JavaFX + MySQL
 * 3. Créer URLClassLoader avec tous les JARs
 * 4. Charger MainApp avec ce classloader
 * 5. Lancer MainApp.main()
 *
 * Résultat :
 * ✅ JavaFX chargé
 * ✅ MySQL chargé
 * ✅ L'application démarre sans erreur
 */
public class AppLauncher {
    //     ↑
    //     Classe lanceur (point d'entrée de l'application)

    // ========== MÉTHODE : LANCER L'APPLICATION ==========

    /**
     * Méthode main() - Point d'entrée de l'application
     *
     * Cette méthode REMPLACE l'appel direct à MainApp.main()
     * Elle prépare l'environnement avant de lancer MainApp
     *
     * @param args - Arguments en ligne de commande (passés à MainApp)
     * @throws Exception - Si erreur lors chargement des JARs
     */
    public static void main(String[] args) throws Exception {
        //                        │                    │
        //                        │                    └─ Peut lever une exception
        //                        └─ Arguments (ignorés)

        /**
         * ÉTAPE 1 : Afficher le message de démarrage
         */
        System.out.println("🚀 Launching JavaFX App with proper class loading...");
        //  ↑
        //  Message en console

        /**
         * ÉTAPE 2 : Récupérer le chemin du dossier .m2 (cache Maven)
         *
         * Maven stocke tous les JARs téléchargés dans ~/.m2/repository
         * Exemple sur Windows : C:\Users\Utilisateur\.m2\repository
         * Exemple sur Linux : /home/utilisateur/.m2/repository
         */
        String userHome = System.getProperty("user.home");
        //      ↑ Récupère le chemin du répertoire utilisateur
        //        Exemple : C:\Users\Utilisateur (Windows)
        //        Exemple : /home/utilisateur (Linux)

        String repoPath = Paths.get(userHome, ".m2", "repository").toString();
        //      ↑ Construit le chemin :
        //        userHome + "\.m2" + "\repository"
        //        Résultat : C:\Users\Utilisateur\.m2\repository

        /**
         * Visualisation de la structure Maven :
         *
         * C:\Users\Utilisateur\.m2\repository\
         * ├─ org\openjfx\                 ← JARs JavaFX
         * │  ├─ javafx-controls\17.0.6\
         * │  │  ├─ javafx-controls-17.0.6.jar
         * │  │  └─ javafx-controls-17.0.6-win.jar
         * │  ├─ javafx-graphics\17.0.6\
         * │  ├─ javafx-base\17.0.6\
         * │  └─ javafx-fxml\17.0.6\
         * ├─ com\mysql\                   ← JAR MySQL
         * │  └─ mysql-connector-j\8.0.33\
         * │     └─ mysql-connector-j-8.0.33.jar
         * └─ com\google\protobuf\         ← JAR dépendance
         *    └─ protobuf-java\3.21.9\
         *       └─ protobuf-java-3.21.9.jar
         */

        /**
         * ÉTAPE 3 : Créer une liste pour stocker tous les URLs des JARs
         */
        List<URL> urls = new ArrayList<>();
        //      ↑ Liste vide qui va contenir les chemins des JARs

        /**
         * ÉTAPE 4 : Ajouter le dossier target/classes (classes compilées)
         *
         * target/classes = Dossier contenant les .class compilés
         * Exemples :
         * - target/classes/com/formation/dao/CategoryDAO.class
         * - target/classes/com/formation/MainApp.class
         */
        urls.add(new File("target/classes").toURI().toURL());
        //   ↑ Ajoute le chemin target/classes
        //      new File("target/classes").toURI().toURL()
        //      Convertit le chemin du fichier en URL

        System.out.println("✅ Added target/classes");
        //  ↑ Message de confirmation

        /**
         * ÉTAPE 5 : Créer un tableau des JARs JavaFX à charger
         *
         * Ces JARs sont essentiels pour que JavaFX fonctionne
         * Ils contiennent les composants graphiques (Button, Label, etc.)
         */
        String[] javafxLibs = {
                //      ↑ Tableau de chemins relatifs (dans le dossier .m2)

                // ========== JARs JavaFX Controls ==========
                "org/openjfx/javafx-controls/17.0.6/javafx-controls-17.0.6.jar",
                //  ↑ Contient : Button, Label, ListView, TextField, etc.

                "org/openjfx/javafx-controls/17.0.6/javafx-controls-17.0.6-win.jar",
                //  ↑ Version Windows (natif) pour performance

                // ========== JARs JavaFX Graphics ==========
                "org/openjfx/javafx-graphics/17.0.6/javafx-graphics-17.0.6.jar",
                //  ↑ Contient : Scene, Canvas, Paint, etc.

                "org/openjfx/javafx-graphics/17.0.6/javafx-graphics-17.0.6-win.jar",
                //  ↑ Version Windows (natif)

                // ========== JAR JavaFX Base ==========
                "org/openjfx/javafx-base/17.0.6/javafx-base-17.0.6.jar",
                //  ↑ Contient : ObservableList, Property, etc.
                //    (classes de base pour toute l'application)

                // ========== JARs JavaFX FXML ==========
                "org/openjfx/javafx-fxml/17.0.6/javafx-fxml-17.0.6.jar",
                //  ↑ Contient : Chargement de fichiers FXML (interfaces XML)

                "org/openjfx/javafx-fxml/17.0.6/javafx-fxml-17.0.6-win.jar"
                //  ↑ Version Windows (natif)
        };

        /**
         * ÉTAPE 6 : Parcourir chaque JAR JavaFX et l'ajouter à la liste
         *
         * Flux :
         * 1. Pour chaque chemin relatif
         * 2. Construire le chemin absolu : repoPath + chemin relatif
         * 3. Vérifier si le fichier existe
         * 4. Si oui : ajouter à la liste
         * 5. Si non : continuer (certains JARs peuvent ne pas exister)
         */
        for (String lib : javafxLibs) {
            //     │         │
            //     │         └─ Chemin relatif (ex: "org/openjfx/javafx-controls/...")
            //     └─ Boucle for-each

            /**
             * Construire le chemin absolu du JAR
             *
             * Exemple :
             * repoPath = C:\Users\User\.m2\repository
             * lib = org/openjfx/javafx-controls/17.0.6/javafx-controls-17.0.6.jar
             * jarFile = C:\Users\User\.m2\repository\org\openjfx\javafx-controls\...
             */
            File jarFile = new File(repoPath, lib);
            //       ↑ Crée un objet File représentant le JAR

            /**
             * Vérifier si le fichier existe
             *
             * Pourquoi ?
             * - Si Maven n'a pas téléchargé le JAR → le fichier n'existe pas
             * - On doit le vérifier avant d'essayer de le charger
             */
            if (jarFile.exists()) {
                //  ↑ true si le fichier existe, false sinon

                /**
                 * Ajouter l'URL du JAR à la liste
                 *
                 * jarFile.toURI().toURL()
                 * Convertit : C:\...\file.jar
                 * En : file:///C:/.../ file.jar (format URL)
                 */
                urls.add(jarFile.toURI().toURL());
                //   ↑ Ajoute l'URL

                /**
                 * Afficher un message de confirmation
                 *
                 * jarFile.getName() = seulement le nom du fichier
                 * Exemple : javafx-controls-17.0.6.jar
                 * (pas le chemin complet)
                 */
                System.out.println("✅ Loaded: " + jarFile.getName());
                //  ↑ Message en console
            }
            //  ↑
            //  Fin du if
        }
        //  ↑
        //  Fin de la boucle

        /**
         * ÉTAPE 7 : Ajouter le JAR MySQL Connector
         *
         * MySQL Connector = Permet la connexion à la BD MySQL
         * Sans ce JAR : SQLException lors de la connexion
         */
        urls.add(
                new File(
                        repoPath + "/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar"
                ).toURI().toURL()
        );
        //  ↑ Ajoute le chemin complet du JAR MySQL

        System.out.println("✅ Loaded: mysql-connector-j-8.0.33.jar");
        //  ↑ Message de confirmation

        /**
         * ÉTAPE 8 : Ajouter le JAR Protobuf (dépendance de MySQL)
         *
         * Protobuf = Bibliothèque utilisée en interne par MySQL Connector
         * C'est une dépendance transitive
         */
        urls.add(
                new File(
                        repoPath + "/com/google/protobuf/protobuf-java/3.21.9/protobuf-java-3.21.9.jar"
                ).toURI().toURL()
        );
        //  ↑ Ajoute le chemin complet du JAR Protobuf

        System.out.println("✅ Loaded: protobuf-java-3.21.9.jar");
        //  ↑ Message de confirmation

        /**
         * ÉTAPE 9 : Créer un URLClassLoader personnalisé
         *
         * URLClassLoader = Chargeur de classe dynamique
         * Paramètres :
         * 1. urls.toArray(new URL[0]) : Tous les JARs à charger
         * 2. ClassLoader.getSystemClassLoader() : Classloader parent (pour les classes système)
         *
         * Ce qu'il fait :
         * - Charge TOUS les JARs en mémoire
         * - Les rend disponibles pour la classe MainApp
         */
        URLClassLoader classLoader = new URLClassLoader(
                urls.toArray(new URL[0]),
                //  ↑ Convertit la List en tableau : [url1, url2, url3, ...]

                ClassLoader.getSystemClassLoader()
                //  ↑ Classloader parent (Windows, Linux, JRE, etc.)
        );
        //  ↑
        //  Crée le classloader personnalisé

        /**
         * ÉTAPE 10 : Définir le classloader du thread actuel
         *
         * Thread.currentThread().setContextClassLoader(classLoader)
         *
         * Effet :
         * - Le thread actuel utilisera maintenant ce classloader
         * - Toutes les classes chargées par ce thread utiliseront nos JARs
         * - Permet à MainApp de trouver javafx et mysql-connector-j
         */
        Thread.currentThread().setContextClassLoader(classLoader);
        //      ↑ Définit le classloader pour ce thread

        /**
         * Visualisation du classloader :
         *
         * Avant :
         * Thread.contextClassLoader = SystemClassLoader
         *   ├─ Peut charger : java.*, javax.*, sun.*
         *   └─ NE peut PAS charger : javafx, mysql
         *
         * Après :
         * Thread.contextClassLoader = URLClassLoader
         *   ├─ Peut charger : java.*, javax.*, sun.*
         *   ├─ Peut charger : javafx.* (depuis JARs dans urls)
         *   ├─ Peut charger : com.mysql.* (depuis JARs dans urls)
         *   └─ Peut charger : com.formation.* (depuis target/classes)
         */

        /**
         * ÉTAPE 11 : Afficher un message de succès
         */
        System.out.println("✅ All libraries loaded!");
        //  ↑ Tous les JARs sont maintenant en mémoire

        System.out.println("🎬 Starting MainApp...\n");
        //  ↑ Prêt à lancer l'application

        /**
         * ÉTAPE 12 : Charger la classe MainApp avec le classloader personnalisé
         *
         * classLoader.loadClass("com.formation.MainApp")
         *
         * Ce qu'il fait :
         * 1. Cherche la classe "MainApp" dans target/classes
         * 2. Charge le fichier .class correspondant
         * 3. Retourne un objet Class<?> représentant MainApp
         */
        Class<?> mainAppClass = classLoader.loadClass("com.formation.MainApp");
        //       ↑ Classe MainApp chargée
        //          (elle a accès à javafx et mysql maintenant)

        /**
         * ÉTAPE 13 : Récupérer la méthode main() de MainApp
         *
         * mainAppClass.getMethod("main", String[].class)
         *
         * Ce qu'il fait :
         * 1. Cherche la méthode "main" dans MainApp
         * 2. Avec paramètre de type String[]
         * 3. Retourne un objet Method représentant main()
         */
        mainAppClass.getMethod("main", String[].class)
                //           ↑ Récupère la méthode main(String[])

                /**
                 * ÉTAPE 14 : Invoquer (exécuter) la méthode main()
                 *
                 * .invoke(null, (Object) args)
                 *
                 * Paramètres :
                 * - null : pas d'instance (main est static)
                 * - (Object) args : les arguments à passer
                 *
                 * Résultat :
                 * Exécute MainApp.main(args)
                 * Qui ensuite exécute Application.launch(args)
                 * Qui affiche la fenêtre JavaFX
                 */
                .invoke(null, (Object) args);
        //  ↑ Exécute MainApp.main(args)

        /**
         * À partir d'ici :
         * - MainApp.main(args) s'exécute
         * - start(Stage stage) est appelée
         * - La fenêtre JavaFX s'affiche
         * - L'utilisateur peut interagir
         */
    }
    //  ↑
    //  Fin de main()
}
//  ↑
//  Fin de la classe AppLauncher
