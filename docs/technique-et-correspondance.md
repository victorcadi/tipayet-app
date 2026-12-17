# Technique et correspondance

| Fonction | Références | Responsable | Tests | Recette |
|---|---|---|---|---|
| Menu, détails, état disponible/épuisé | UC1–3, US01–03, RG10 | `HomeController.menu/detail`, `PlatRepository` | `OrderJourneyIntegrationTest`, `HomeControllerTest` | R-01 à R-03 |
| Panier de session, résumé responsive et coordonnées | UC4/6, US04–06 | `HomeController.ajouter/panier/formulaire/menu` | `OrderJourneyIntegrationTest`, `HomeControllerTest` | R-04 à R-07 |
| Checkout, prix serveur, snapshots, référence | UC5/8, US08–09, règles de commande | `HomeController.valider`, entités JPA | `HomeControllerTest` | R-08, R-09 |
| Authentification et gestion commandes | UC9/16, US10/19, RG04–05 | `SecurityConfig`, `AdminController` | `SecurityIntegrationTest`, `OrderJourneyIntegrationTest` | R-10, R-19, T-02 |
| Gestion disponibilité/plats | UC10–15, US11–18 | `AdminController`, `PlatRepository` | `SecurityIntegrationTest`, recette navigateur restante | R-11 à R-18 |
| Photos et allergènes renseignés par le gérant | UC12/13, US14/16 | `PhotoStorageService`, `AllergeneService`, `AdminController` | `PhotoStorageServiceTest`, `AllergeneServiceTest`, `OrderJourneyIntegrationTest` | R-14, R-16 |

## Fonctionnement

Le panier est une map identifiant/quantité dans la session ; le navigateur ne transmet aucun prix. Le checkout recharge chaque plat, refuse les indisponibilités, prix/quantités invalides, crée le client puis la commande et ses lignes dans la transaction HTTP. Les lignes mémorisent nom et prix pour garder l’historique. Spring Security protège `/gerant/**` et utilise CSRF sur les POST. L’identifiant administrateur n’est configuré que par environnement. Les photos acceptées sont PNG/JPEG, 5 Mo maximum, validées par signature et décodage, ramenées à 1600 px maximum et réencodées, puis écrites sous un nom UUID dans un répertoire configurable hors JAR. Les allergènes sont saisis explicitement par le gérant ; aucune liste prédéfinie n’est présentée.

## Vie privée, accessibilité et sobriété

Finalité : contacter le client à propos de sa commande. La durée de conservation reste à décider par le responsable. Les vues utilisent des éléments sémantiques, labels et boutons clavier. Ceci ne remplace pas un audit RGAA. Pas de scripts applicatifs tiers requis ; les maquettes existantes chargent toutefois des ressources externes, à retirer/auto-héberger lors d’une passe de performance.

| Données de démonstration | Profil `dev` uniquement, exclu si `prod` est actif | `DemoDataInitializer` | `DemoDataInitializerTest` (idempotence et profil) | N/A |

Le seed ajoute uniquement les trois noms exacts `TEST — Démo ...` manquants ; il ne renseigne aucun allergène, ne remplace aucune donnée et n'est jamais activé en production.