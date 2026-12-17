# 07 — Cahier de recette

**Projet :** TiPayet — application web de commande du snack traiteur PAYET
**Version du cahier :** 1.0
**Date de préparation :** 17/12/2026
**État initial :** tests non exécutés — tous les cas sont à tester
**Environnement de recette :** à compléter (URL, version de l'application, navigateur, appareil)

---

## 1. Objectif

Ce cahier permet de vérifier que les fonctionnalités de TiPayet correspondent aux besoins et aux critères d'acceptation
définis pour le projet.

Il sert à la recette manuelle réalisée par le développeur, le formateur et les personnes qui testent l'application
pendant la présentation.

**Important :** aucun test n'a été exécuté lors de la rédaction de ce document. Les colonnes « Obtenu » et « Statut »
doivent être complétées pendant la recette. Ne pas indiquer « Conforme » sans avoir réellement effectué le test.

## 2. Périmètre de la recette

### Parcours client

- Accéder au menu depuis le QR code ou l'adresse publique.
- Consulter les plats, les photos, les prix, les descriptions, les allergènes et les disponibilités.
- Composer et modifier le panier.
- Renseigner ses coordonnées.
- Valider une commande et afficher la confirmation.
- Le paiement est effectué en espèces au snack. Aucun paiement en ligne n'est prévu.

### Parcours gérant

- Se connecter à l'administration.
- Accéder à l'accueil gérant, puis à la liste des commandes ou à la liste des plats.
- Consulter les commandes et les informations nécessaires pour contacter le client.
- Passer une commande à l'état « Prête ».
- Ajouter, modifier ou supprimer un plat.
- Activer ou désactiver la disponibilité d'un plat.

### Décision fonctionnelle à jour : aucun créneau de retrait

Les anciennes spécifications mentionnent le choix d'un créneau de retrait (US07, UC7 et règles RG22/RG23). Cette
fonction est **abandonnée dans la version actuelle** : le client ne choisit pas d'heure de retrait.

À la place, le formulaire de commande indique :

> Dès que votre commande sera prête, le gérant vous appellera au numéro indiqué.

Le gérant appelle le client lorsque la commande est prête. Cette décision remplace les anciennes exigences de sélection
d'un créneau dans le présent cahier de recette. Les documents 01 à 06 devront être harmonisés ultérieurement pour éviter
les contradictions.

Les plages horaires pendant lesquelles le site accepte les commandes (anciennement 9 h–11 h et 16 h–19 h) sont un sujet
distinct du choix d'un créneau de retrait. Leur maintien et leur configuration restent à confirmer avant de les tester.

## 3. Préparation de la recette

Avant les tests :

1. Déployer ou démarrer la version de l'application à tester.
2. Préparer au moins deux plats de test : un disponible et un épuisé.
3. Préparer un compte gérant valide.
4. Préparer une commande de test avec des coordonnées fictives ou autorisées.
5. Vérifier que les photos et les allergènes de test sont des données de démonstration validées.
6. Effectuer les tests client sur téléphone en priorité, puis vérifier l'affichage ordinateur.

**Données de test conseillées :**

- Plat disponible : Cari poulet — 9,50 €.
- Plat épuisé : Rougail saucisse — 10,00 €.
- Client fictif : Alex Test — 06 00 00 00 00.
- E-mail facultatif : test@example.invalid.

Ne pas utiliser les coordonnées personnelles d'un vrai client pendant la présentation en classe.

## 4. Statuts des tests

| Statut         | Signification                                                                    |
|----------------|----------------------------------------------------------------------------------|
| À tester       | Le test n'a pas encore été exécuté.                                              |
| Conforme       | Le résultat obtenu correspond au résultat attendu.                               |
| Non conforme   | Le résultat obtenu ne correspond pas au résultat attendu.                        |
| Bloqué         | Le test n'a pas pu être exécuté à cause d'un prérequis ou d'une anomalie.        |
| Non applicable | La fonctionnalité n'est pas incluse dans la version livrée ; justifier ce choix. |

Pour chaque test, renseigner la colonne **Obtenu** avec le résultat réellement observé (message affiché, état, numéro de
commande ou anomalie). En cas de non-conformité, noter le problème et créer une anomalie à corriger.

---

## 5. Cas de recette fonctionnelle

Un cas de recette est associé à chaque User Story de la spécification fonctionnelle. Les références UC reprennent le
diagramme de cas d'utilisation ; les références US reprennent le document `04-specs-fonctionnelles.md`.

| Id   | UC / US liée                                                   | Étapes                                                                                                                                                                                 | Résultat attendu                                                                                                                                                                                                                          | Obtenu | Statut   |
|------|----------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------|----------|
| R-01 | UC1 / US01 — Consulter le menu                                 | 1. Scanner le QR code ou ouvrir l'adresse publique. 2. Afficher la page d'accueil.                                                                                                     | Le menu du jour s'affiche. Les plats proposés et leurs prix sont visibles.                                                                                                                                                                | —      | À tester |
| R-02 | UC2 / US02 — Consulter une fiche repas                         | 1. Ouvrir un plat depuis le menu.                                                                                                                                                      | La fiche affiche le nom, le prix, la description, les allergènes renseignés et la photo lorsqu'elle existe.                                                                                                                               | —      | À tester |
| R-03 | UC3 / US03 — Consulter les disponibilités                      | 1. Préparer un plat disponible et un plat épuisé. 2. Ouvrir le menu côté client. 3. Essayer de sélectionner le plat épuisé.                                                            | Les deux états sont clairement identifiables. Le plat épuisé ne peut pas être ajouté au panier.                                                                                                                                           | —      | À tester |
| R-04 | UC4 / US04 — Ajouter un plat au panier                         | 1. Ouvrir un plat disponible. 2. L'ajouter au panier.                                                                                                                                  | Le plat apparaît dans le panier avec une quantité de 1 et le prix correspondant.                                                                                                                                                          | —      | À tester |
| R-05 | UC4 / US05 — Modifier le panier                                | 1. Ajouter deux plats ou deux portions. 2. Utiliser + puis −. 3. Supprimer un plat ou ramener sa quantité à zéro selon le fonctionnement prévu.                                        | Les quantités et le total sont recalculés correctement. Un article supprimé ne figure plus dans le panier.                                                                                                                                | —      | À tester |
| R-06 | UC6 / US06 — Renseigner les coordonnées                        | 1. Accéder au formulaire depuis le panier. 2. Essayer de valider sans prénom, nom ou téléphone. 3. Renseigner ces trois champs sans e-mail puis valider.                               | Les champs prénom, nom et téléphone sont obligatoires. L'e-mail est facultatif. Le formulaire bloque les champs obligatoires manquants et accepte une commande sans e-mail.                                                               | —      | À tester |
| R-07 | UC5 / US07 révisée — Information sur la préparation            | 1. Ouvrir le formulaire de coordonnées. 2. Vérifier les informations affichées avant validation.                                                                                       | Aucun choix de créneau de retrait n'est demandé. Le client est informé que le gérant l'appellera lorsque sa commande sera prête.                                                                                                          | —      | À tester |
| R-08 | UC5 / US08 — Valider une commande                              | 1. Composer un panier avec un plat disponible. 2. Renseigner les coordonnées obligatoires. 3. Valider une seule fois la commande.                                                      | La commande est enregistrée et reçoit un numéro ou une référence permettant de la retrouver dans l'administration.                                                                                                                        | —      | À tester |
| R-09 | UC8 / US09 — Recevoir une confirmation                         | 1. Terminer une commande valide. 2. Consulter l'écran de confirmation.                                                                                                                 | Une confirmation s'affiche avec un récapitulatif de la commande. Elle rappelle que le gérant appellera le client lorsque la commande sera prête et que le paiement se fait en espèces au snack.                                           | —      | À tester |
| R-10 | UC9 / US10 — Se connecter à l'administration                   | 1. Ouvrir l'adresse d'administration sans être connecté. 2. Se connecter avec des identifiants valides. 3. Refaire un essai avec un mot de passe erroné.                               | L'accès à l'administration est protégé. Les identifiants valides ouvrent l'espace gérant ; les identifiants invalides ne donnent pas accès aux pages protégées.                                                                           | —      | À tester |
| R-11 | UC10/UC11 / US11 — Ajouter un plat                             | 1. Se connecter. 2. Ouvrir la liste des plats. 3. Ajouter un plat avec au minimum son nom et son prix. 4. Enregistrer.                                                                 | Le plat est enregistré et apparaît dans la liste des plats. Les données saisies sont conservées.                                                                                                                                          | —      | À tester |
| R-12 | UC10/UC11 / US12 — Modifier un plat                            | 1. Ouvrir un plat existant. 2. Modifier son nom, son prix ou sa description. 3. Enregistrer. 4. Consulter le menu client.                                                              | Les nouvelles informations sont enregistrées et affichées côté client.                                                                                                                                                                    | —      | À tester |
| R-13 | UC10/UC11 / US13 — Supprimer un plat                           | 1. Choisir un plat de test. 2. Demander sa suppression et confirmer. 3. Consulter le menu client.                                                                                      | Le plat supprimé n'apparaît plus dans le menu proposé aux clients. Les anciennes commandes ne doivent pas perdre leur récapitulatif.                                                                                                      | —      | À tester |
| R-14 | UC12 / US14 — Ajouter une photo                                | 1. Créer ou modifier un plat. 2. Ajouter une image autorisée. 3. Enregistrer puis afficher le plat côté client.                                                                        | La photo est enregistrée, associée au bon plat et s'affiche correctement.                                                                                                                                                                 | —      | À tester |
| R-15 | UC12 / US15 — Réutiliser une ancienne photo *(complémentaire)* | 1. Ouvrir la création ou la modification d'un plat. 2. Choisir une photo déjà enregistrée dans le catalogue. 3. Enregistrer.                                                           | Si la bibliothèque de photos est présente dans la version livrée, l'ancienne photo peut être réutilisée et apparaît sur le plat choisi. Si cette fonction n'est pas livrée, indiquer « Non applicable » et ne pas bloquer la recette MVP. | —      | À tester |
| R-16 | UC13 / US16 — Renseigner les allergènes                        | 1. Créer ou modifier un plat de test. 2. Renseigner ses allergènes à partir de la recette et des informations fournisseurs validées. 3. Enregistrer et consulter la fiche côté client. | Les allergènes saisis par le gérant sont affichés sur la fiche du plat. Aucune information d'allergène ne doit être inventée par l'application.                                                                                           | —      | À tester |
| R-17 | UC14/UC15 / US17 — Désactiver un plat                          | 1. Depuis la liste des plats gérant, passer un plat de « Disponible » à « Épuisé » avec le bouton ON/OFF. 2. Ouvrir ou actualiser le menu client. 3. Essayer de commander ce plat.     | L'état « Épuisé » est enregistré et visible côté client. Le plat ne peut plus être ajouté ni validé dans une nouvelle commande.                                                                                                           | —      | À tester |
| R-18 | UC14/UC15 / US18 — Réactiver un plat                           | 1. Passer un plat « Épuisé » à « Disponible ». 2. Consulter le menu côté client. 3. Ajouter le plat au panier.                                                                         | L'état « Disponible » est enregistré et le plat redevient commandable côté client.                                                                                                                                                        | —      | À tester |
| R-19 | UC16 / US19 — Consulter les commandes                          | 1. Valider une commande côté client. 2. Se connecter à l'espace gérant. 3. Ouvrir la liste puis le détail de la commande.                                                              | La commande apparaît avec sa référence, le nom et le téléphone du client, les plats, les quantités et son état. Aucun créneau de retrait n'est attendu. Le gérant peut contacter le client et marquer la commande comme prête.            | —      | À tester |
| R-20 | UC17 / US20 — Être averti d'une nouvelle commande              | 1. Laisser l'espace gérant ouvert. 2. Valider une nouvelle commande côté client. 3. Observer l'espace gérant.                                                                          | Le gérant est averti de l'arrivée d'une nouvelle commande selon le mécanisme prévu dans l'application (mise à jour automatique et/ou alerte sonore ou visuelle). Le canal définitif doit être indiqué dans la documentation.              | —      | À tester |

---

## 6. Contrôles transversaux

Ces vérifications complètent les cas fonctionnels. Elles couvrent l'affichage mobile-first, l'accessibilité, la
protection des données et la sobriété technique.

| Id   | Domaine                          | Étapes                                                                                                                                                                                                           | Résultat attendu                                                                                                                                                                                                                                                           | Obtenu | Statut   |
|------|----------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------|----------|
| T-01 | Responsive / mobile-first        | 1. Ouvrir le parcours client sur un téléphone. 2. Refaire le test sur un ordinateur. 3. Parcourir le menu, le panier et le formulaire.                                                                           | Le contenu reste lisible et utilisable. Aucun élément essentiel n'est coupé et aucun défilement horizontal injustifié n'apparaît. Sur ordinateur, le panier est visible à côté du menu si cette disposition est implémentée.                                               | —      | À tester |
| T-02 | Sécurité / accès                 | 1. Sans connexion, tenter d'ouvrir directement une URL d'administration. 2. Après connexion, ouvrir la même URL.                                                                                                 | Sans authentification, les données et pages de gestion ne sont pas accessibles. Après authentification, le gérant peut accéder aux fonctions autorisées.                                                                                                                   | —      | À tester |
| T-03 | RGAA / clavier                   | 1. Parcourir les pages avec Tab et Maj+Tab. 2. Activer les boutons avec Entrée ou Espace. 3. Vérifier que le focus est visible. 4. Tester les champs de formulaire au clavier.                                   | L'ordre de navigation est logique, les actions principales sont utilisables au clavier et le focus reste visible.                                                                                                                                                          | —      | À tester |
| T-04 | RGAA / lisibilité et formulaires | 1. Vérifier les contrastes des textes et composants. 2. Vérifier les libellés des champs. 3. Déclencher une erreur de formulaire. 4. Vérifier que l'état d'un plat n'est pas indiqué uniquement par une couleur. | Les informations restent compréhensibles sans dépendre uniquement de la couleur. Les champs ont des libellés et les erreurs sont identifiables et associées aux champs concernés.                                                                                          | —      | À tester |
| T-05 | RGPD / minimisation              | 1. Parcourir le formulaire client. 2. Vérifier les données réellement demandées. 3. Tenter d'accéder aux coordonnées d'une commande depuis une page publique.                                                    | Seules les données nécessaires sont demandées ; l'e-mail reste facultatif. Les coordonnées et commandes des clients ne sont pas exposées publiquement. Une information de confidentialité et une durée de conservation doivent être définies avant une utilisation réelle. | —      | À tester |
| T-06 | Éco-conception                   | 1. Ouvrir les pages principales avec les outils réseau du navigateur. 2. Relever le poids des images et le nombre de requêtes. 3. Repérer les ressources chargées plusieurs fois sans nécessité.                 | Les photos sont redimensionnées/compressées pour leur affichage ; les ressources inutiles et requêtes répétitives sont évitées. Noter les mesures observées : aucun seuil chiffré n'étant défini dans le besoin, ne pas déclarer la conformité sur une valeur inventée.    | —      | À tester |
| T-07 | Mise en ligne / QR code          | 1. Ouvrir l'adresse publique depuis un téléphone connecté à un réseau mobile. 2. Scanner le QR code utilisé pour la présentation.                                                                                | Le site est accessible sans être sur le réseau local de développement et le QR code mène à la bonne page publique.                                                                                                                                                         | —      | À tester |

---

## 7. Parcours conseillé pour la démonstration en classe (10 à 15 minutes)

Pour présenter le fonctionnement principal sans perdre de temps, suivre cet ordre :

1. **Client — menu :** scanner le QR code, consulter les plats, ouvrir une fiche.
2. **Client — panier :** ajouter un plat, modifier sa quantité et vérifier le total.
3. **Client — commande :** saisir prénom, nom et téléphone ; montrer qu'aucun créneau n'est demandé et que le gérant
   appellera lorsque la commande sera prête.
4. **Client — confirmation :** valider et afficher le numéro/récapitulatif de commande, ainsi que le paiement en
   espèces.
5. **Gérant — commandes :** se connecter, retrouver la commande, afficher ses détails et la passer à « Prête ».
6. **Gérant — plats :** basculer un plat de « Disponible » à « Épuisé », puis montrer l'effet côté client.

Si le temps le permet, montrer ensuite l'ajout ou la modification d'un plat.

## 8. Bilan de recette

À compléter après les tests.

| Indicateur                          | Résultat                                                  |
|-------------------------------------|-----------------------------------------------------------|
| Nombre de cas fonctionnels exécutés | À compléter                                               |
| Nombre de cas conformes             | À compléter                                               |
| Nombre de cas non conformes         | À compléter                                               |
| Nombre de cas bloqués               | À compléter                                               |
| Nombre de cas non applicables       | À compléter                                               |
| Anomalies bloquantes restantes      | À compléter                                               |
| Décision de recette                 | Acceptée / Acceptée avec réserves / Refusée — à compléter |

### Anomalies constatées

| Référence du test | Description de l'anomalie      | Gravité | Correction effectuée / à faire | Nouveau résultat |
|-------------------|--------------------------------|---------|--------------------------------|------------------|
| —                 | À compléter pendant la recette | —       | —                              | —                |

### Validation

- **Testeur(s) :** à compléter
- **Date de la recette :** à compléter
- **Version testée :** à compléter
- **Observations :** à compléter

---

## 9. Évolutions documentaires à reporter après la recette

Les documents fonctionnels existants contiennent encore l'ancien choix de créneau de retrait. Pour garder une
documentation cohérente, mettre à jour après validation :

- `04-specs-fonctionnelles.md` : remplacer US07 et son critère d'acceptation par l'information « le gérant appellera
  lorsque la commande sera prête » ; actualiser le backlog et la story map.
- `04-specs-fonctionnelles.md` : retirer ou reformuler les règles RG22 et RG29 qui imposent un créneau de retrait ;
  conserver les horaires d'ouverture des commandes uniquement s'ils sont confirmés comme règle distincte.
- Diagramme de cas d'utilisation : retirer « Choisir un créneau de retrait » et représenter l'information sur l'appel du
  gérant si nécessaire.

Le parcours automatisé du menu vérifie également le résumé du panier : il affiche articles et total, se place à droite à
partir de 900 px et revient sous le catalogue sur les écrans plus étroits. Le rendu à 390, 768 et 1440 px n'a pas été
inspecté dans un navigateur pendant cette recette.
