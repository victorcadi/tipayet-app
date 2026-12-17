# Compte-rendu

# COMPTE RENDU DE RÉUNION

## Projet de création d'une application de commande en ligne – Snack traiteur PAYET

### 1. Présentation du contexte

Monsieur PAYET est gérant d'un snack traiteur proposant quotidiennement plusieurs plats cuisinés, principalement des caris. Il assure seul l'ensemble de son activité, de la préparation des repas jusqu'à l'encaissement des clients.

Actuellement, les commandes sont principalement effectuées par téléphone et par messages. Cette organisation lui fait perdre beaucoup de temps, notamment pendant la période de forte activité du matin.

Il souhaite donc mettre en place une application web permettant à ses clients de consulter les repas disponibles et de réserver directement leurs commandes en ligne.

### 2. Organisation actuelle de l'activité

- **Horaires de préparation :** la cuisine commence dès 6 h du matin.
- **Prise de commandes actuelle :** principalement entre 9 h et 11 h.
- **Période de forte sollicitation :** entre 10 h et 11 h, période durant laquelle Monsieur PAYET reçoit de nombreux appels.
- **Fin de service habituelle :** aux alentours de 14 h.
- **Horaires souhaités :** possibilité de maintenir l'activité jusqu'à 18 h.
- **Offre quotidienne :** environ 3 à 4 caris différents par jour.
- **Volume d'activité :** environ 200 couverts par jour.
- **Organisation humaine :** Monsieur PAYET travaille seul et gère toutes les étapes de son activité.

### 3. Besoins fonctionnels exprimés

#### A. Espace client

L'application devra permettre aux clients de commander facilement depuis leur smartphone, sans avoir à contacter directement le gérant.

Les fonctionnalités attendues sont :

- Accéder au menu grâce à un QR code, dont l'emplacement reste à définir (sur les tables ou à l'entrée du snack).
- Consulter les repas disponibles du jour.
- Visualiser les photos des plats.
- Consulter les fiches repas avec les prix et les allergènes.
- Ajouter des repas dans un panier.
- Renseigner leurs informations personnelles : nom, prénom et numéro de téléphone. L'adresse e-mail pourra être proposée en complément.
- Valider leur réservation directement depuis l'application.
- Choisir un créneau de retrait parmi les horaires proposés.

**Important :** le paiement s'effectuera exclusivement en espèces, directement auprès du snack. L'application servira uniquement à réserver les repas et non à effectuer un paiement en ligne.

#### B. Espace administrateur

Monsieur PAYET devra disposer d'un espace de gestion simple et rapide à utiliser.

Les fonctionnalités attendues sont :

- Ajouter de nouvelles fiches repas.
- Modifier les informations des plats.
- Ajouter des photos des repas.
- Renseigner les allergènes présents dans chaque préparation.
- Réutiliser les anciennes photos pour constituer progressivement un catalogue de plats.
- Afficher ou masquer les repas disponibles.
- Signaler en temps réel l'indisponibilité d'un plat.
- Consulter les commandes reçues.
- Accéder aux informations des clients.
- Recevoir les nouvelles commandes directement sur son téléphone.

### 4. Gestion des photos et du catalogue

Monsieur PAYET souhaite prendre des photos de ses plats quotidiennement.

L'objectif est de constituer progressivement une bibliothèque de photos afin de pouvoir réutiliser les images des plats déjà photographiés.

Cela permettra de faciliter la mise à jour quotidienne du menu et d'éviter de devoir reprendre systématiquement de nouvelles photos pour les mêmes préparations.

Le catalogue devra donc permettre de conserver les fiches repas et leurs photographies pour une utilisation ultérieure.

### 5. Horaires de prise de commandes

Les plages horaires souhaitées pour la réservation des repas sont les suivantes :

| Période | Horaires |
|---|---|
| Commandes du matin | 9 h à 11 h |
| Commandes du soir | 16 h à 19 h |

Ces créneaux devront être configurables dans l'application.

Le fonctionnement précis des commandes du soir reste à confirmer, notamment par rapport à l'horaire de fermeture souhaité à 18 h.

### 6. Contraintes budgétaires et techniques

Monsieur PAYET a exprimé plusieurs contraintes concernant la réalisation de l'application :

- **Budget maximal :** 400 €.
- **Type de financement :** paiement unique.
- **Abonnement :** aucun abonnement mensuel ou annuel accepté.
- **Hébergement :** souhait d'une solution en ligne sans frais d'hébergement récurrents.
- **Accessibilité :** application accessible depuis un smartphone via un navigateur web.
- **Simplicité :** interface intuitive et rapide à prendre en main.
- **Délai :** livraison de l'application dans les meilleurs délais.

### 7. Objectifs du projet

Le développement de cette application doit permettre de :

1. Réduire considérablement les appels téléphoniques et les messages.
2. Centraliser les commandes des clients.
3. Simplifier la gestion quotidienne des repas.
4. Informer les clients sur les disponibilités en temps réel.
5. Faciliter la consultation des menus et des allergènes.
6. Faire gagner du temps à Monsieur PAYET pendant les périodes de forte activité.
7. Proposer un service de réservation accessible et simple d'utilisation.

### 8. Points restant à définir

Certains éléments devront être précisés avant le début du développement :

- Emplacement définitif du QR code : tables, entrée ou les deux.
- Fonctionnement exact des commandes du soir, compte tenu des horaires d'ouverture souhaités.
- Modalités de choix des créneaux de retrait.
- Gestion des quantités disponibles pour chaque plat.
- Type de notification souhaité pour les nouvelles commandes.
- Confirmation de commande envoyée au client.
- Durée de conservation des données personnelles.
- Solution technique permettant un hébergement en ligne sans frais récurrents.

### 9. Conclusion

À la suite de cet échange, le besoin principal de Monsieur PAYET est clairement identifié : disposer d'une application web de réservation de repas qui lui permette de réduire le temps consacré aux appels et aux messages.

La solution devra être simple, rapide, accessible par QR code et adaptée à son fonctionnement quotidien.

Une attention particulière devra être portée à la gestion des disponibilités en temps réel, à la réception des commandes sur son téléphone et à la simplicité de l'espace administrateur.

Le projet devra respecter un budget maximal de 400 €, sans abonnement, et être livré dans les meilleurs délais.

## Parcours du client

Choisir un ou plusieurs plats -> Passer sa commande -> Validation de sa commande -> Paiement sur place -> Reception de la commande

## Benchmark

Comparaison de 3 solutions existantes

1. **BiteTwo**
   - A garder : Gestion des plats indisponibles en temps réel.
   - A retirer : Les statistiques avancées de fréquentation et de chiffre d'affaires, non prioritaires

2. **DineEasy**
   - A garder : Notifications sonores à chaque nouvelle commande.
   - A retirer : La traduction automatique en plusieurs langues

3. **Thmenu**
   - A garder : QR code fixe qui reste valable même lorsque le menu est modifié.
   - A retirer : Les statistiques de scans par table, peu pertinentes pour l'activité du gérant
