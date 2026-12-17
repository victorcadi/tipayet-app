# TiPayet — consignes permanentes pour Codex

## Objectif
Développer l'application web TiPayet existante, simplement et sans réécriture inutile. Le gérant travaille seul en cuisine : l'administration mobile doit être rapide, claire et minimaliste.

## Références
- Lire `07-cahier-de-recette.md` en priorité : il contient les comportements attendus et les décisions fonctionnelles à jour.
- Consulter `01-cadrage.md` à `06-maquette.md` seulement pour les détails utiles à la tâche en cours.
- Les templates de `src/main/resources/templates/html/` proviennent de Stitch à partir des maquettes Figma : les conserver et les connecter à Thymeleaf plutôt que les refaire sans raison.

## Décisions fonctionnelles impératives
- Pas de créneau de retrait. Le client saisit uniquement prénom, nom et téléphone ; aucun e-mail n'est demandé.
- Afficher au client : « Dès que votre commande sera prête, le gérant vous appellera au numéro indiqué. »
- Paiement en espèces sur place ; aucun paiement en ligne.
- Plat disponible = commandable ; plat épuisé = non commandable. La disponibilité doit être vérifiée côté serveur au moment de la validation.
- Administration gérant : accueil minimal avec accès à la liste des commandes et à la liste des plats ; commandes consultables et passage à l'état « Prête » ; plats créables, modifiables et activables/désactivables.
- Ne pas inventer d'allergènes : afficher les données saisies et validées par le gérant.

## Règles de développement
- Commencer par examiner le code existant avant toute modification.
- Ne pas recréer le projet, changer de framework ou réécrire tous les templates.
- Conserver Maven, Java, Spring Boot, Spring MVC, Thymeleaf, Spring Security et PostgreSQL en place, sauf problème démontré. Le profil `dev` utilise PostgreSQL local ; le profil `prod` utilise Neon.
- Le compte gérant local du profil dev est fourni par `application-dev.properties`, fichier local exclu de Git. Aucun compte de production n'est créé par défaut ; ses identifiants sont fournis par un mécanisme de secrets d'environnement.
- Ne pas ajouter de dépendance sans expliquer sa nécessité. Des dépendances de test existent déjà dans `pom.xml` ; vérifier avant d'en ajouter.
- Vérifier l'usage de Spring Data REST, OAuth2 Client et Springdoc avant de les supprimer ou de les étendre.
- Préférer de petites modifications ciblées et réutiliser les entités, repositories, controllers et vues existants.
- Ajouter une couche métier/service uniquement si elle clarifie une logique réellement nécessaire.
- Ne jamais faire confiance aux prix, quantités ou disponibilités transmis par le navigateur : recalculer/valider côté serveur.
- Ne pas exposer les coordonnées ou commandes des clients publiquement ; protéger les routes gérant.
- Garder le site mobile-first, accessible au clavier, lisible et sobre en ressources.
- Documenter les responsabilités utiles et relier les fonctionnalités aux références UC/US/RG. Pas de commentaires superflus.
- Pour chaque tâche : limiter le périmètre, indiquer les fichiers modifiés et les vérifications manuelles possibles. Ne pas traiter des évolutions hors demande.

## Tests
La recette manuelle est décrite dans `07-cahier-de-recette.md`. Les tests automatisés sont obligatoires pour les comportements métier et de sécurité ; utiliser les dépendances déjà présentes et lancer `scripts/verify.ps1` en profil dev. Les tests ne remplacent pas la recette manuelle.

## Méthode de travail
Une tâche à la fois : audit court, modification ciblée, compilation, résumé concis. Ne pas démarrer une refactorisation générale sans demande explicite.
