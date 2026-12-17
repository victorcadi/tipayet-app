# Specifications fonctionnelles

## Diagramme de cas d'utilisation

![Diagramme de cas d'utilisation](dcu-0.svg)

## Users stories

### Le client

| Cas d'utilisation             | User stories                                                                                                                                                 |
|-------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Consulter le menu**         | En tant que client, je veux consulter le menu du jour afin de connaître les repas proposés par le snack.                                                     |
|                               | En tant que client, je veux consulter les fiches repas avec leurs photos, leurs prix et leurs allergènes afin de choisir mon repas en connaissance de cause. |
|                               | En tant que client, je veux voir les plats disponibles et indisponibles afin de ne pas commander un repas épuisé.                                            |
| **Composer son panier**       | En tant que client, je veux ajouter plusieurs repas à mon panier afin de préparer ma commande avant de la valider.                                           |
|                               | En tant que client, je veux modifier les quantités ou supprimer un repas de mon panier afin de corriger ma sélection.                                        |
| **Passer une réservation**    | En tant que client, je veux renseigner mon nom, mon prénom et mon numéro de téléphone afin que le gérant puisse identifier ma commande.                      |
|                               | En tant que client, je veux pouvoir renseigner mon adresse e-mail afin de recevoir éventuellement les informations relatives à ma réservation.               |
|                               | En tant que client, je veux choisir un créneau de retrait afin de récupérer ma commande au moment souhaité.                                                  |
|                               | En tant que client, je veux valider ma réservation afin que le gérant puisse préparer ma commande.                                                           |
| **Recevoir une confirmation** | En tant que client, je veux recevoir une confirmation après avoir validé ma réservation afin de m'assurer que ma commande a bien été enregistrée.            |

### Le gérant

| Cas d'utilisation             | User stories                                                                                                                                               |
|-------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Se connecter**              | En tant que gérant, je veux me connecter à mon espace administrateur afin de sécuriser l'accès à la gestion de mon snack.                                  |
| **Gérer les fiches repas**    | En tant que gérant, je veux ajouter un nouveau repas afin de proposer les plats du jour aux clients.                                                       |
|                               | En tant que gérant, je veux modifier les informations d'un repas afin de mettre à jour son prix ou sa description.                                         |
|                               | En tant que gérant, je veux supprimer un repas du catalogue afin de retirer les plats que je ne propose plus.                                              |
| **Gérer les photos**          | En tant que gérant, je veux ajouter des photos à mes fiches repas afin de présenter visuellement mes plats aux clients.                                    |
|                               | En tant que gérant, je veux réutiliser les anciennes photos de mes repas afin de ne pas devoir photographier plusieurs fois les mêmes plats.               |
| **Renseigner les allergènes** | En tant que gérant, je veux renseigner les allergènes présents dans chaque repas afin d'informer les clients sur la composition des plats.                 |
|                               | En tant que gérant, je veux signaler qu'un repas est indisponible afin que les clients ne puissent plus le réserver.                                       |
| **Consulter les commandes**   | En tant que gérant, je veux consulter les commandes reçues afin de connaître les repas à préparer et les informations des clients.                         |
| **Recevoir une notification** | En tant que gérant, je veux recevoir une notification lorsqu'une nouvelle commande est validée afin de ne pas avoir à consulter constamment l'application. |

## Critères d'acceptation

### Le client

#### US01 – Consulter le menu

**User Story :** En tant que client, je veux consulter le menu du jour afin de connaître les plats proposés par le
snack.

- **Étant donné** que le client accède à l'application via le QR code.
- **Quand** il ouvre la page d'accueil.
- **Alors** le menu du jour s'affiche avec les repas proposés et leurs prix.

#### US02 – Consulter les fiches repas

**User Story :** En tant que client, je veux consulter les fiches repas afin de connaître les caractéristiques des
plats.

- **Étant donné** qu'un repas est présent dans le catalogue.
- **Quand** le client sélectionne ce repas.
- **Alors** sa fiche affiche son nom, sa photo si disponible, son prix, sa description et ses allergènes renseignés.

#### US03 – Consulter les disponibilités

**User Story :** En tant que client, je veux voir les plats disponibles afin de ne pas réserver un repas épuisé.

- **Étant donné** que certains repas sont déclarés indisponibles par le gérant.
- **Quand** le client consulte le menu.
- **Alors** les repas indisponibles sont clairement identifiés et ne peuvent pas être ajoutés au panier.

#### US04 – Ajouter des repas au panier

**User Story :** En tant que client, je veux ajouter plusieurs repas à mon panier afin de préparer ma commande.

- **Étant donné** qu'un repas est disponible.
- **Quand** le client clique sur « Ajouter au panier ».
- **Alors** le repas apparaît dans son panier avec la quantité et le prix correspondant.

#### US05 – Modifier le panier

**User Story :** En tant que client, je veux modifier mon panier afin de corriger ma sélection avant de valider ma
réservation.

- **Étant donné** que le panier contient au moins un repas.
- **Quand** le client modifie une quantité ou supprime un repas.
- **Alors** le panier est actualisé et le montant total est recalculé.

#### US06 – Renseigner ses coordonnées

**User Story :** En tant que client, je veux renseigner mes coordonnées afin que le gérant puisse identifier ma
commande.

- **Étant donné** que le client souhaite valider son panier.
- **Quand** il accède au formulaire de réservation.
- **Alors** il peut renseigner son nom, son prénom et son numéro de téléphone.

#### US07 – Choisir un créneau de retrait

**User Story :** En tant que client, je veux choisir un créneau de retrait afin de récupérer ma commande au moment
souhaité.

- **Étant donné** que des créneaux de retrait sont configurés par le gérant.
- **Quand** le client accède au choix du créneau.
- **Alors** seuls les créneaux disponibles sont proposés.

#### US08 – Valider une réservation

**User Story :** En tant que client, je veux valider ma réservation afin que le gérant puisse préparer ma commande.

- **Étant donné** que le panier contient des repas disponibles et que les coordonnées du client sont renseignées.
- **Quand** le client confirme sa réservation.
- **Alors** la commande est enregistrée dans l'application.

#### US09 – Recevoir une confirmation

**User Story :** En tant que client, je veux recevoir une confirmation afin de m'assurer que ma réservation a bien été
enregistrée.

- **Étant donné** que le client a validé sa réservation.
- **Quand** l'application enregistre correctement la commande.
- **Alors** un message de confirmation s'affiche avec un récapitulatif de la réservation.

### Le gérant

#### US10 – Se connecter

**User Story :** En tant que gérant, je veux me connecter à mon espace administrateur afin de sécuriser l'accès à la
gestion de mon snack.

- **Étant donné** que le gérant possède des identifiants valides.
- **Quand** il renseigne ses identifiants et valide la connexion.
- **Alors** il accède à son espace administrateur.

#### US11 – Ajouter un repas

**User Story :** En tant que gérant, je veux ajouter un nouveau repas afin de proposer les plats du jour aux clients.

- **Étant donné** que le gérant est connecté à son espace administrateur.
- **Quand** il renseigne le nom, le prix et les informations du repas puis valide.
- **Alors** le nouveau repas est enregistré dans le catalogue.

#### US12 – Modifier un repas

**User Story :** En tant que gérant, je veux modifier les informations d'un repas afin de mettre à jour son prix ou sa
description.

- **Étant donné** qu'un repas existe dans le catalogue.
- **Quand** le gérant modifie ses informations et enregistre les changements.
- **Alors** les nouvelles informations sont sauvegardées et affichées aux clients.

#### US13 – Supprimer un repas

**User Story :** En tant que gérant, je veux supprimer un repas du catalogue afin de retirer les plats que je ne propose
plus.

- **Étant donné** qu'un repas existe dans le catalogue.
- **Quand** le gérant demande sa suppression et confirme son choix.
- **Alors** le repas n'apparaît plus dans le menu client.

#### US14 – Ajouter une photo

**User Story :** En tant que gérant, je veux ajouter des photos à mes fiches repas afin de présenter visuellement mes
plats.

- **Étant donné** qu'une fiche repas existe.
- **Quand** le gérant ajoute une photo au format accepté.
- **Alors** la photo est enregistrée et associée à la fiche repas.

#### US15 – Réutiliser les anciennes photos

**User Story :** En tant que gérant, je veux réutiliser les anciennes photos de mes repas afin de ne pas devoir
photographier plusieurs fois les mêmes plats.

- **Étant donné** que des photos sont déjà enregistrées dans le catalogue.
- **Quand** le gérant souhaite ajouter un repas déjà photographié.
- **Alors** il peut sélectionner une ancienne photo et l'associer à sa nouvelle fiche repas.

#### US16 – Renseigner les allergènes

**User Story :** En tant que gérant, je veux renseigner les allergènes présents dans chaque repas afin d'informer les
clients.

- **Étant donné** que le gérant crée ou modifie une fiche repas.
- **Quand** il sélectionne les allergènes présents dans la préparation et enregistre la fiche.
- **Alors** les allergènes renseignés sont affichés sur la fiche repas côté client.

#### US17 – Signaler un repas indisponible

**User Story :** En tant que gérant, je veux signaler qu'un repas est indisponible afin que les clients ne puissent plus
le réserver.

- **Étant donné** qu'un repas est affiché comme disponible dans le menu.
- **Quand** le gérant le passe en statut « Indisponible ».
- **Alors** le changement est immédiatement enregistré.

#### US18 – Réactiver un repas

**User Story :** En tant que gérant, je veux réactiver un repas lorsqu'il est de nouveau disponible afin de permettre
aux clients de le commander.

- **Étant donné** qu'un repas est déclaré indisponible.
- **Quand** le gérant le passe en statut « Disponible ».
- **Alors** le repas redevient réservable et apparaît comme disponible dans le menu client.

#### US19 – Consulter les commandes

**User Story :** En tant que gérant, je veux consulter les commandes reçues afin de connaître les repas à préparer et
les informations des clients.

- **Étant donné** que des commandes ont été enregistrées.
- **Quand** le gérant ouvre son espace de gestion des commandes.
- **Alors** il retrouve les commandes avec le nom du client, son numéro de téléphone, les repas réservés, les quantités
  et le créneau de retrait.

#### US20 – Recevoir une notification

**User Story :** En tant que gérant, je veux recevoir une notification lorsqu'une nouvelle commande est validée afin de
ne pas avoir à consulter constamment l'application.

- **Étant donné** que le gérant a autorisé les notifications sur son téléphone.
- **Quand** un client valide une nouvelle réservation.
- **Alors** le gérant reçoit une notification l'informant de l'arrivée d'une nouvelle commande.

## Backlog MoSCoW

| Ordre | Élément                                                         | Priorité | État    |
|------:|-----------------------------------------------------------------|----------|---------|
|     1 | Accéder au menu via un QR code                                  | Must     | À faire |
|     2 | Consulter les repas du jour                                     | Must     | À faire |
|     3 | Consulter les fiches repas (photos, prix, allergènes)           | Must     | À faire |
|     4 | Consulter les disponibilités des repas                          | Must     | À faire |
|     5 | Ajouter des repas au panier                                     | Must     | À faire |
|     6 | Modifier les quantités et supprimer un repas du panier          | Must     | À faire |
|     7 | Renseigner son nom, prénom et numéro de téléphone               | Must     | À faire |
|     8 | Choisir un créneau de retrait                                   | Must     | À faire |
|     9 | Valider une réservation sans paiement en ligne                  | Must     | À faire |
|    10 | Recevoir une confirmation de réservation                        | Must     | À faire |
|    11 | Se connecter à l'espace administrateur                          | Must     | À faire |
|    12 | Ajouter, modifier et supprimer des fiches repas                 | Must     | À faire |
|    13 | Ajouter des photos aux fiches repas                             | Must     | À faire |
|    14 | Renseigner les allergènes des repas                             | Must     | À faire |
|    15 | Signaler un repas indisponible en temps réel                    | Must     | À faire |
|    16 | Consulter les commandes reçues                                  | Must     | À faire |
|    17 | Recevoir une notification de nouvelle commande sur le téléphone | Must     | À faire |
|    18 | Configurer les horaires de réservation (9 h-11 h et 16 h-19 h)  | Must     | À faire |
|    19 | Gérer les quantités disponibles par repas                       | Should   | À faire |
|    20 | Réutiliser les anciennes photos du catalogue                    | Should   | À faire |
|    21 | Réactiver un repas indisponible                                 | Should   | À faire |
|    22 | Renseigner une adresse e-mail facultative                       | Could    | À faire |
|    23 | Filtrer et rechercher les commandes                             | Could    | À faire |
|    24 | Consulter des statistiques sur les commandes                    | Could    | À faire |
|    25 | Mettre en place un paiement en ligne                            | Won't    | Écarté  |
|    26 | Créer un compte client avec mot de passe                        | Won't    | Écarté  |
|    27 | Mettre en place un système d'abonnement payant                  | Won't    | Écarté  |
|    28 | Développer une application mobile native à installer            | Won't    | Écarté  |

## Story Map

### Parcours client

| Activités    | 1. Accéder au menu | 2. Consulter les repas      | 3. Composer son panier | 4. Réserver                        | 5. Confirmer              |
|--------------|--------------------|-----------------------------|------------------------|------------------------------------|---------------------------|
| User Stories | Scanner le QR code | Voir les photos et prix     | Ajouter un repas       | Renseigner son prénom              | Recevoir une confirmation |
|              | Accéder au menu    | Consulter les allergènes    | Modifier les quantités | Renseigner son téléphone           | Voir le récapitulatif     |
|              |                    | Vérifier les disponibilités | Supprimer un repas     | Renseigner son e-mail (facultatif) |                           |
|              |                    |                             |                        | Choisir un créneau de retrait      |                           |
| Priorité MVP | Must               | Must                        | Must                   | Must                               | Must                      |
| Évolutions   | -                  | Rechercher un plat          | -                      | -                                  | Historique des commandes  |

### Parcours gérant

| Activités    | 1. Se connecter           | 2. Gérer les repas               | 3. Gérer les disponibilités        | 4. Gérer les commandes                |
|--------------|---------------------------|----------------------------------|------------------------------------|---------------------------------------|
| User Stories | Se connecter à son espace | Ajouter un repas                 | Signaler un repas indisponible     | Consulter les commandes               |
|              |                           | Modifier un repas                | Réactiver un repas                 | Voir les coordonnées du client        |
|              |                           | Supprimer un repas               | Modifier les quantités disponibles | Voir les repas réservés               |
|              |                           | Ajouter une photo                |                                    | Voir les créneaux de retrait          |
|              |                           | Réutiliser une ancienne photo    |                                    | Recevoir une notification             |
|              |                           | Renseigner les allergènes        |                                    |                                       |
| Priorité MVP | Must                      | Must                             | Must                               | Must                                  |
| Évolutions   | -                         | Bibliothèque de photos améliorée | Gestion avancée des stocks         | Filtrer les commandes et statistiques |

## Règles de gestion

### Accès à l'application

| Référence | Règle de gestion                                                                                  |
|-----------|---------------------------------------------------------------------------------------------------|
| RG01      | L'application doit être accessible depuis un QR code placé sur les tables ou à l'entrée du snack. |
| RG02      | Le client doit pouvoir accéder à l'application depuis un navigateur web, sans installation.       |
| RG03      | L'accès au menu doit être possible sans création de compte client.                                |
| RG04      | Seul le gérant dispose d'un accès à l'espace administrateur.                                      |
| RG05      | Le gérant doit s'authentifier avant de pouvoir gérer les repas et les commandes.                  |

### Gestion des repas

| Référence | Règle de gestion                                                                    |
|-----------|-------------------------------------------------------------------------------------|
| RG06      | Le gérant peut créer, modifier et supprimer une fiche repas.                        |
| RG07      | Chaque fiche repas doit comporter au minimum un nom et un prix.                     |
| RG08      | Chaque fiche repas peut contenir une description et une photo.                      |
| RG09      | Les allergènes présents doivent être renseignés et affichés sur chaque fiche repas. |
| RG10      | Le menu doit présenter les repas proposés pour la journée.                          |
| RG11      | Le gérant doit pouvoir réutiliser les photos déjà enregistrées dans le catalogue.   |
| RG12      | Le menu propose généralement entre 3 et 4 caris par jour.                           |

### Gestion des disponibilités

| Référence | Règle de gestion                                                                                        |
|-----------|---------------------------------------------------------------------------------------------------------|
| RG13      | Chaque repas doit posséder un statut : disponible ou indisponible.                                      |
| RG14      | Le gérant peut modifier le statut d'un repas à tout moment.                                             |
| RG15      | Lorsqu'un repas devient indisponible, le changement doit être visible immédiatement côté client.        |
| RG16      | Un repas indisponible ne peut plus être ajouté au panier.                                               |
| RG17      | Le gérant peut réactiver un repas lorsqu'il est de nouveau disponible.                                  |
| RG18      | Les quantités disponibles doivent pouvoir être prises en compte si cette fonctionnalité est développée. |

### Gestion des réservations

| Référence | Règle de gestion                                                                                           |
|-----------|------------------------------------------------------------------------------------------------------------|
| RG19      | Le client doit composer son panier avant de valider sa réservation.                                        |
| RG20      | Le client doit renseigner son nom, son prénom et son numéro de téléphone pour réserver.                    |
| RG21      | L'adresse e-mail est facultative.                                                                          |
| RG22      | Le client doit choisir un créneau de retrait autorisé.                                                     |
| RG23      | Les réservations sont possibles de 9 h à 11 h et de 16 h à 19 h.                                           |
| RG24      | Une réservation ne peut être validée que si les repas commandés sont disponibles.                          |
| RG25      | Une fois validée, la réservation doit être enregistrée dans l'application.                                 |
| RG26      | Le client doit recevoir une confirmation après validation de sa réservation.                               |
| RG27      | Le paiement s'effectue uniquement en espèces, directement au snack. Aucun paiement en ligne n'est proposé. |

### Gestion des commandes

| Référence | Règle de gestion                                                                                                       |
|-----------|------------------------------------------------------------------------------------------------------------------------|
| RG28      | Toute réservation validée doit apparaître dans l'espace administrateur.                                                |
| RG29      | Chaque commande doit comporter les coordonnées du client, les repas commandés, les quantités et le créneau de retrait. |
| RG30      | Le gérant doit pouvoir consulter les commandes reçues.                                                                 |
| RG31      | Le gérant doit recevoir une notification lorsqu'une nouvelle commande est validée.                                     |
| RG32      | Les informations des commandes doivent rester consultables par le gérant après leur validation.                        |

### Contraintes techniques et économiques

| Référence | Règle de gestion                                                         |
|-----------|--------------------------------------------------------------------------|
| RG33      | Le budget total de réalisation ne doit pas dépasser 400 €.               |
| RG34      | Le projet ne doit pas nécessiter d'abonnement payant récurrent.          |
| RG35      | L'application doit être accessible en ligne.                             |
| RG36      | L'application doit être utilisable sur smartphone.                       |
| RG37      | La solution doit être simple à utiliser pour un gérant travaillant seul. |
| RG38      | Le développement doit privilégier une livraison rapide.                  |
