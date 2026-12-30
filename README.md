# Floralis Studio - API REST

## Présentation

J'ai choisi de réaliser une API REST pour un atelier de fleurs
qui propose des bouquets personnalisés selon différentes occasions
comme les anniversaires, les mariages et la Saint-Valentin.

L'idée est de permettre la personnalisation des bouquets avec
une couleur, une lettre en fleurs, un emballage et un message
à transmettre au destinataire.

## Outils utilisés

- Kotlin
- Spring Boot
- Gradle
- Spring Data JPA
- H2 Database
- Android Studio
- Postman

## Organisation du projet

Le projet est organisé en quatre packages principaux.

- entity : les classes Occasion, Bouquet et Livraison.
- repository : les interfaces qui héritent de JpaRepository.
- service : les méthodes CRUD et les vérifications.
- controller : les méthodes qui reçoivent les requêtes HTTP.

## Base de données

J'ai choisi H2 pour sa simplicité de configuration.
J'ai utilisé le mode fichier pour conserver les données
après l'arrêt de l'application.

La base contient trois tables.

| Table | Rôle |
|-------|------|
| OCCASION | Enregistrer les différentes occasions |
| BOUQUET | Enregistrer les compositions florales et les prix |
| LIVRAISON | Enregistrer les informations de livraison et de personnalisation |

Un bouquet est associé à une occasion par la clé étrangère
occasion_id. Une livraison est associée à un bouquet par
la clé étrangère bouquet_id.

## Lancement du projet

Ouvrir le projet dans Android Studio puis exécuter
la commande suivante dans le terminal PowerShell.

    .\gradlew.bat bootRun

## Accès à l'API

- http://localhost:8080/api/occasions
- http://localhost:8080/api/bouquets
- http://localhost:8080/api/livraisons

Chaque ressource permet d'afficher, rechercher par identifiant,
ajouter, modifier et supprimer des données.

## Accès à la console H2

- URL : http://localhost:8080/h2-console
- JDBC URL : jdbc:h2:file:./data/floralis
- User Name : sa
- Password : laisser vide

## Tests avec Postman

J'ai utilisé Postman pour tester les opérations GET, POST,
PUT et DELETE ainsi que les cas d'erreur.

La collection contient 19 requêtes.
Le fichier JSON est disponible dans le dépôt.

Pour ajouter une livraison, il faut d'abord créer une occasion,
puis un bouquet associé à cette occasion.

Pour la suppression, il faut respecter l'ordre inverse
pour les données liées.

1. Livraison
2. Bouquet
3. Occasion

## Réalisé par

Aya Sourt DevOAM
