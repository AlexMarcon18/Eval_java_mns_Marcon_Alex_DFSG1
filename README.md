# 🎮 Ma Collection de Jeux Vidéo

Une application web Spring Boot pour gérer votre collection personnelle de jeux vidéo.

## 🚀 Fonctionnalités

- **Gestion des jeux** : Ajouter, modifier, supprimer et consulter vos jeux
- **Gestion des genres** : Organiser vos jeux par catégories
- **Recherche et filtres** : Trouvez rapidement vos jeux par titre, statut ou genre
- **Interface moderne** : Design responsive avec Bootstrap 5
- **Base de données H2** : Données persistantes en mémoire avec console web

## 🛠 Technologies utilisées

- **Backend** : Spring Boot 3.5.6, Spring Data JPA, Hibernate
- **Base de données** : H2 (en mémoire)
- **Frontend** : Thymeleaf, Bootstrap 5, Bootstrap Icons
- **Java** : Version 21

## 📋 Prérequis

- Java 21 ou supérieur
- Maven 3.6 ou supérieur

## 🚀 Démarrage rapide

1. **Cloner le projet**

   ```bash
   git clone <url-du-repo>
   cd monAppJavaEvalMNS
   ```

2. **Compiler et lancer l'application**

   ```bash
   ./mvnw spring-boot:run
   ```

   Ou sur Windows :

   ```bash
   mvnw.cmd spring-boot:run
   ```

3. **Accéder à l'application**
   - Application web : http://localhost:8080
   - Console H2 : http://localhost:8080/h2-console
     - URL JDBC : `jdbc:h2:mem:testdb`
     - Username : `sa`
     - Password : `password`

## 📱 Utilisation

### Page d'accueil

- Vue d'ensemble de votre collection
- Statistiques (nombre de jeux, genres)
- Aperçu des jeux récents

### Gestion des jeux

- **Liste** : `/jeux` - Voir tous vos jeux avec filtres
- **Détail** : `/jeux/{id}` - Informations complètes d'un jeu
- **Ajout** : `/jeux/nouveau` - Ajouter un nouveau jeu
- **Modification** : `/jeux/{id}/modifier` - Modifier un jeu existant

### Gestion des genres

- **Liste** : `/genres` - Voir tous les genres
- **Détail** : `/genres/{id}` - Jeux d'un genre spécifique
- **Ajout** : `/genres/nouveau` - Créer un nouveau genre

## 🎯 Fonctionnalités avancées

### Filtres et recherche

- Recherche par titre de jeu
- Filtrage par statut (À jouer, En cours, Terminé, Abandonné)
- Filtrage par genre
- Combinaison de plusieurs filtres

### Données enrichies

- Notes personnelles (sur 10)
- Temps de jeu enregistré
- Statut de progression
- Relations many-to-many entre jeux et genres

## 🗄 Structure de la base de données

### Table `jeux`

- `id` (PK)
- `titre` (obligatoire)
- `description`
- `developpeur`
- `editeur`
- `date_sortie`
- `plateforme`
- `note` (0-10)
- `statut`
- `temps_jeu` (heures)

### Table `genres`

- `id` (PK)
- `nom` (obligatoire, unique)
- `description`

### Table de liaison `jeu_genre`

- `jeu_id` (FK)
- `genre_id` (FK)

## 🔧 Configuration

L'application utilise la base de données H2 en mémoire. Les données sont automatiquement chargées au démarrage avec des exemples de jeux et genres.

Pour modifier la configuration, éditez le fichier `src/main/resources/application.properties`.

## 📊 Données de démonstration

L'application se lance avec des données d'exemple :

- 8 jeux populaires (The Witcher 3, Cyberpunk 2077, Elden Ring, etc.)
- 8 genres (Action, RPG, Aventure, Stratégie, etc.)
- Relations et notes pré-configurées

## 🐛 Dépannage

### L'application ne démarre pas

- Vérifiez que Java 21 est installé : `java -version`
- Vérifiez que Maven est installé : `mvn -version`

### Erreur de port

- L'application utilise le port 8080 par défaut
- Modifiez `server.port` dans `application.properties` si nécessaire

### Problème de base de données

- Accédez à la console H2 : http://localhost:8080/h2-console
- Vérifiez les tables et données

## 📝 API REST (bonus)

L'application expose également des endpoints REST :

- `GET /api/jeux` - Liste des jeux (JSON)
- `GET /api/jeux/{id}` - Détail d'un jeu (JSON)
- `GET /api/genres` - Liste des genres (JSON)
- `GET /api/genres/{id}` - Détail d'un genre (JSON)

## 🎨 Personnalisation

L'interface utilise Bootstrap 5 avec des couleurs personnalisées. Vous pouvez modifier le style dans le fichier `templates/layout.html`.

## 📄 Licence

Ce projet est un exemple d'évaluation Spring Boot.
