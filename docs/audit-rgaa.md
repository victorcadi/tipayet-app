# Audit d’accessibilité RGAA — TiPayet

**Référentiel :** RGAA 4.1.2 — [critères et tests officiels](https://accessibilite.numerique.gouv.fr/methode/criteres-et-tests/)<br>
**Date :** 17 décembre 2026<br>
**Périmètre :** les 11 écrans Thymeleaf cités ci-dessous, avec inspection statique des templates et un échantillon de rendu local.

> Cet audit est partiel. Il ne constitue pas une déclaration de conformité RGAA. « Non vérifié » signifie que les tests RGAA requis n’ont pas tous été réalisés pour le critère, même si des indices favorables existent dans le code ou l’échantillon observé.

## Méthode et limites

- Référentiel officiel RGAA 4.1.2 consulté.
- Inspection statique des 11 templates de `src/main/resources/templates/html/` : titres, formulaires, images, liens, scripts, rôles/états, styles de focus et structure.
- Instance locale `http://localhost:8080` consultée dans Brave. Inspection visuelle par capture et arbre d’accessibilité des pages Menu du jour client et Menu du jour gérant ; arbre d’accessibilité également consulté pour la fiche plat, Modifier un plat et Ajouter un plat.
- Vérification clavier ponctuelle sur la liste des plats gérant : le focus est visible sur le lien de la photo.
- Calcul indicatif des contrastes à partir des jetons CSS des maquettes (pas d’analyse des styles calculés sur toutes les pages) : `#242926/#F5F2EB = 13,23:1`, `#555D56/#F5F2EB = 6,09:1`, `#B43C1B/#FFFFFF = 5,83:1`, `#256B4A/#EAF3EE = 5,66:1`, `#7A230D/#FBECE8 = 8,81:1`. Les couleurs de texte principales échantillonnées dépassent 4,5:1 ; la vérification exhaustive des états, tailles et styles calculés reste à faire.
- Extension axe DevTools 4.142.1 / axe-core 4.14.1 exécutée sur `/gerant` et `/menu` (menu en viewport responsive 768 px) : 0 problème automatique signalé sur chacune de ces deux captures. Ce résultat ne couvre ni les autres pages ni les parcours et états dynamiques. Lighthouse n’a pas été exécuté.
- Aucun lecteur d’écran n’a été utilisé. L’arbre d’accessibilité du navigateur ne remplace pas un essai avec lecteur d’écran.
- Contrôle visuel ponctuel de `/menu` à 768 px dans le navigateur : rendu observé, largeur du contenu contenue dans le viewport. Contrôle visuel de l’accueil gérant à 390 px effectué précédemment dans cette session. Pas de contrôle à 1440 px, des 11 pages dans toutes les largeurs, du zoom 200/400 %, des espacements de texte, ni des états vide/rempli, erreur, épuisé/inactif et connecté/déconnecté. Aucune disponibilité n’a été basculée et aucune commande n’a été créée pour préserver la base locale.

### Pages incluses

1. Menu du jour client
2. Fiche plat client
3. Mon panier
4. Vos informations
5. Commande confirmée
6. Espace gérant
7. Commandes
8. Commande à traiter
9. Menu du jour gérant
10. Modifier un plat
11. Ajouter un plat

### Résultats par critère

La table recense les critères par identifiant. Les critères non applicables le sont au périmètre actuel des templates. Les critères applicables non examinés par l’ensemble des tests RGAA sont conservés « Non vérifié », même quand une correction ciblée a été apportée.

| Critère RGAA | Page concernée | Résultat | Défaut constaté | Correction effectuée |
|---|---|---|---|---|
| 1.1 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.2 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.3 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.4 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.5 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.6 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.7 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.8 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 1.9 | Les 11 vues client et gérant, surtout menu, fiche et listes de plats | Non vérifié | Les balises image trouvées portent une alternative dans les templates ; pertinence et caractère décoratif/informatif à évaluer image par image. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 2.2 | Les 11 vues | Non applicable | Aucun cadre intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 3.3 | Catalogue client et menu gérant vus ; les autres vues sont à contrôler | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 4.4 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.5 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.6 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.7 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.8 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.9 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.10 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.11 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.12 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 4.13 | Les 11 vues | Non applicable | Aucun média audio, vidéo ou média temporel/non temporel intégré dans les 11 templates examinés. | Aucune correction nécessaire pour ce périmètre. |
| 5.5 | Listes des commandes et des plats | Non applicable | Aucun tableau de données HTML ; le contenu tabulaire supposé est présenté en listes/cartes. | Aucune correction nécessaire pour ce périmètre. |
| 5.6 | Listes des commandes et des plats | Non applicable | Aucun tableau de données HTML ; le contenu tabulaire supposé est présenté en listes/cartes. | Aucune correction nécessaire pour ce périmètre. |
| 5.7 | Listes des commandes et des plats | Non applicable | Aucun tableau de données HTML ; le contenu tabulaire supposé est présenté en listes/cartes. | Aucune correction nécessaire pour ce périmètre. |
| 5.8 | Listes des commandes et des plats | Non applicable | Aucun tableau de données HTML ; le contenu tabulaire supposé est présenté en listes/cartes. | Aucune correction nécessaire pour ce périmètre. |
| 8.8 | Les 11 vues | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 8.9 | Les 11 vues | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 8.10 | Les 11 vues | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 10.10 | Les 11 vues et paramètres d'affichage | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 10.11 | Les 11 vues et paramètres d'affichage | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 10.12 | Les 11 vues et paramètres d'affichage | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 10.13 | Les 11 vues et paramètres d'affichage | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 10.14 | Les 11 vues et paramètres d'affichage | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 11.11 | Panier, coordonnées client et formulaires gérant | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 11.12 | Panier, coordonnées client et formulaires gérant | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |
| 11.13 | Panier, coordonnées client et formulaires gérant | Non vérifié | Les tests complets du critère n’ont pas été réalisés sur toutes les pages et tous les états. | Aucune conclusion de conformité ; contrôle complet encore requis. |

| 2.1 | Les 11 vues client et gerant | Non applicable | Aucun contenu en cadre detecte dans les 11 templates inspectes. | Aucune correction necessaire pour ce perimetre. |
| 3.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 3.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 4.1 | Les 11 vues client et gerant | Non applicable | Aucun contenu multimedia audio/video detecte dans les 11 templates inspectes. | Aucune correction necessaire pour ce perimetre. |
| 4.2 | Les 11 vues client et gerant | Non applicable | Aucun contenu multimedia audio/video detecte dans les 11 templates inspectes. | Aucune correction necessaire pour ce perimetre. |
| 4.3 | Les 11 vues client et gerant | Non applicable | Aucun contenu multimedia audio/video detecte dans les 11 templates inspectes. | Aucune correction necessaire pour ce perimetre. |
| 5.1 | Les 11 vues client et gerant | Non applicable | Aucun tableau de donnees HTML detecte ; cartes et listes utilisees. | Aucune correction necessaire pour ce perimetre. |
| 5.2 | Les 11 vues client et gerant | Non applicable | Aucun tableau de donnees HTML detecte ; cartes et listes utilisees. | Aucune correction necessaire pour ce perimetre. |
| 5.3 | Les 11 vues client et gerant | Non applicable | Aucun tableau de donnees HTML detecte ; cartes et listes utilisees. | Aucune correction necessaire pour ce perimetre. |
| 5.4 | Les 11 vues client et gerant | Non applicable | Aucun tableau de donnees HTML detecte ; cartes et listes utilisees. | Aucune correction necessaire pour ce perimetre. |
| 6.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 6.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 7.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 7.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 7.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 7.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 7.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.6 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 8.7 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 9.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 9.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 9.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 9.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.6 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.7 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.8 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 10.9 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.6 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.7 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.8 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.9 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 11.10 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.6 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.7 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.8 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.9 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.10 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 12.11 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.1 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.2 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.3 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.4 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.5 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.6 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.7 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.8 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.9 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.10 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.11 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
| 13.12 | Les 11 vues client et gerant | Non vérifié | Tests prescrits non realises sur toutes les pages et situations applicables ; conclusion impossible. | Completer les tests officiels avant de conclure. |
## Corrections apportées pendant cet audit

- Les indicateurs « À préparer » et « Plats disponibles » de Commande à traiter ne sont plus des titres de niveau 2 placés avant le titre de niveau 1 ; leur apparence est conservée.
- Les liens de navigation précédente/suivante sans destination ne sont plus des liens activables vers la commande courante.
- Ajout du focus visible aux liens vers le détail d’une commande, aux liens téléphoniques et au lien panier de la barre latérale desktop.
- Les erreurs de validation serveur sont exposées par une alerte dans les formulaires gérant. L’échec serveur avec coordonnées client vides revient au panier avec une explication annoncée comme alerte.
- Les boutons de filtres du menu synchronisent maintenant leur apparence et `aria-pressed`. Ils n’altèrent pas la visibilité des plats ; l’effet métier distinct des deux filtres n’est pas défini par les données disponibles. Ce point reste à clarifier et à contrôler.
- Aucun changement des entités, du modèle métier ou des données de la base.

## Contrôles manuels nécessaires

1. Parcourir chaque vue avec Tab/Maj+Tab et Entrée/Espace, vérifier le focus et l’ordre sur ordinateur et téléphone.
2. Tester un lecteur d’écran (NVDA/Firefox ou NVDA/Chrome) sur les 11 vues ; vérifier annonces des titres, groupes, deux interrupteurs, validation et erreurs.
3. Exécuter axe-core puis examiner et trier manuellement chaque résultat ; exécuter Lighthouse Accessibility comme indicateur complémentaire seulement.
4. Mesurer les couleurs réellement calculées dans les états disponible/épuisé, actif/inactif, focus, erreur et désactivé.
5. Contrôler zoom 200 % et 400 %, largeur 320/390 px, espacements de texte (RGAA 10.12), orientation et absence de défilement horizontal injustifié.
6. Refaire le contrôle avec catalogue vide/rempli, panier vide/rempli, erreurs de formulaire, utilisateur authentifié/non authentifié, plat actif/inactif et disponible/épuisé.
7. Clarifier la fonction des filtres « Aujourd’hui » et « Nos plats » ; ils annoncent aujourd’hui un état de sélection sans filtrer les résultats.

## Conclusion

L’inspection a permis des corrections ciblées, mais la majorité des critères restent **Non vérifiés** car les tests RGAA complets, les contrôles d’interaction sur tous les états, l’analyse automatisée et le lecteur d’écran n’ont pas été exécutés. TiPayet ne peut pas être déclarée conforme au RGAA 4.1.2 à l’issue de cet audit.
