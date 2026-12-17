# Guide gérant

1. Configurez `TIPAYET_ADMIN_USER` et `TIPAYET_ADMIN_PASSWORD` dans l’environnement de lancement, puis ouvrez `/gerant` et connectez-vous.
2. Ouvrez **Liste des commandes**. La page se rafraîchit automatiquement toutes les 30 secondes.
3. Vérifiez le nom, les plats, les quantités et l’état. Touchez le numéro de téléphone pour appeler le client.
4. Utilisez **Marquer comme prête** après préparation. Le statut est enregistré et le client peut alors être appelé.
5. Dans **Liste des plats**, ajoutez ou modifiez les informations du plat. Utilisez « Rendre épuisé » ou « Rendre disponible » ; le menu client reflète immédiatement l’état.
6. « Retirer du menu » désactive le plat sans effacer l’historique des commandes.
7. Dans la création ou modification d’un plat, vous pouvez envoyer un PNG/JPEG jusqu’à 5 Mo et saisir les allergènes confirmés, séparés par des virgules ou retours à la ligne. Les fichiers sont stockés sous `./storage/photos` par défaut. Configurez `TIPAYET_PHOTO_DIR` vers un emplacement persistant pour les déploiements.

Les allergènes doivent être vérifiés à partir de la recette et des informations fournisseurs. Une durée de conservation des coordonnées et les horaires définitifs sont à confirmer avant l’exploitation réelle.
