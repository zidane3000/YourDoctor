# YourDoctor

Application Android en Java pour explorer les cabinets de Meknès par spécialité. Les 17 catégories regroupent 67 fiches issues du projet initial. Ces données statiques peuvent être obsolètes.

## Fonctionnement

1. Choisir une spécialité pour afficher ses repères sur Google Maps.
2. Toucher un repère pour consulter les informations du cabinet.
3. Facultatif — demander l’affichage de sa position approximative. La carte fonctionne aussi sans autoriser la localisation.

Cette version ne nécessite ni compte utilisateur ni serveur Firebase.

## Lancer le projet

Utiliser JDK 8, le SDK Android 30 et les Build Tools 30.0.3. Le projet fournit Gradle 6.5 et utilise le plugin Android 4.1.2.

1. Ouvrir la racine du dépôt dans Android Studio.
2. Activer Maps SDK for Android dans Google Cloud et créer une clé restreinte à cette API, au package `com.example.home` et à l’empreinte SHA-1 du certificat de signature.
3. Ajouter `MAPS_API_KEY=VOTRE_CLE` dans le fichier local `local.properties`. Ne pas le versionner. La variable d’environnement `MAPS_API_KEY` est également acceptée.
4. Exécuter le module `app` sur un appareil ou un émulateur avec les services Google Play.

La compilation et les tests fonctionnent sans clé. L’affichage des cartes exige une clé valide. Une clé intégrée à une application Android reste extractible de l’APK.

## Vérification

Sous Windows, depuis la racine du projet, exécuter la commande suivante.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Sous Linux ou macOS, utiliser `./gradlew`. Les tests locaux vérifient le catalogue, les coordonnées et le manifeste. Ils ne remplacent pas un essai sur appareil.

## Code

- [Carte et permissions](app/src/main/java/com/example/home/ClinicMapActivity.java)
- [Choix de la spécialité](app/src/main/java/com/example/home/MainActivity.java)
- [Tests du catalogue](app/src/test/java/com/example/home/MapContractTest.java)

[Zidane Benlamlih](https://github.com/zidane3000)
