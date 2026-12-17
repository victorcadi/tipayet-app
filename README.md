# TiPayet

Application Spring Boot / Thymeleaf de commande de plats pour le snack Payet. Le parcours client fonctionne sans compte ; l’administration gérant est authentifiée.

## Prérequis et démarrage

- Java 25 et PostgreSQL local.
- Le profil `dev` utilise PostgreSQL local et met à jour le schéma. Les paramètres locaux, y compris le compte gérant de développement, résident dans `application-dev.properties`, ignoré par Git.
- Le profil `prod` cible Neon PostgreSQL ; son compte gérant doit être fourni séparément par secrets d'environnement. Aucun identifiant de production par défaut n'est créé.
- `$env:SPRING_PROFILES_ACTIVE='dev'; .\mvnw.cmd spring-boot:run` depuis PowerShell.
- Lancer les tests avec `.\scripts\verify.ps1`.

En `dev`, le compte gérant local est configuré dans le fichier de propriétés ignoré de Git et son mot de passe est encodé en BCrypt au démarrage. Hors dev, configurer `TIPAYET_ADMIN_USER` et `TIPAYET_ADMIN_PASSWORD` par le gestionnaire de secrets de l'environnement. Les secrets ne sont pas écrits dans les logs. Les formulaires POST conservent la protection CSRF. Routes gérant : `/gerant`.

## Fonctionnalités

Menu issu de la base, disponibilité, panier de session avec résumé latéral sur grand écran et sous le menu sur téléphone, coordonnées (prénom, nom, téléphone uniquement), validation en transaction avec prix et nom instantanés, référence serveur, confirmation paiement en espèces. Le gérant consulte les commandes, appelle via `tel:`, marque prête, et gère les plats et leurs allergènes.

## Architecture

- `entity` : plats, allergènes, clients, commandes, lignes et snapshots.
- `repository` : accès Spring Data JPA.
- `HomeController` : menu, panier de session et commande ; prix et disponibilité relus au checkout.
- `AdminController` : opérations gérant, toutes protégées par `SecurityConfig`.
- `templates/html` : vues Thymeleaf issues des maquettes, reliées aux modèles.
- `src/test` : tests unitaires métier ; `scripts/verify.ps1` lance toute la suite en profil dev.

Les horaires de commande (09–11 h / 16–19 h ou fermeture à 18 h) ne sont pas appliqués : ils doivent être confirmés avant production. Photos PNG/JPEG limitées à 5 Mo stockées dans `./storage/photos` par défaut, configurable avec `TIPAYET_PHOTO_DIR` pour un disque persistant hors JAR. Le nom stocké est généré par UUID ; le fichier est vérifié par type MIME et signature/décodage, puis redimensionné à 1600 px maximum et réencodé côté serveur.

## Données, confidentialité et exploitation

Seuls prénom, nom et téléphone sont recueillis pour traiter la commande. Les commandes et coordonnées sont derrière l’authentification. Définir la durée de conservation avec le gérant avant usage réel ; ne pas conserver de données de test réelles.

Pas de tracker ni de dépendance JavaScript d’application ; les vues essentielles sont mobiles et les contrôles HTML natifs. Vérifications d’accessibilité intégrées : langue française, titres, libellés, focus navigateur, boutons natifs et textes d’état. Un audit RGAA complet et les essais aux largeurs 390/768/1440 restent à effectuer.

Déploiement : construire avec Java 25 et `./mvnw package`, fournir la configuration DB et le compte admin par secrets d’environnement, conserver PostgreSQL et les médias dans un stockage persistant, terminer HTTPS et recette avant ouverture publique. Ne pas utiliser le profil prod pour le développement.

## Données locales de démonstration

Au démarrage avec le profil `dev` sans le profil `prod`, TiPayet ajoute au besoin trois plats `TEST — Démo ...` avec prix fictifs et descriptions de test. Deux sont disponibles, un est épuisé ; aucun allergène n'est prérempli. Le seed est idempotent, conserve les données existantes et n'est pas chargé en production.