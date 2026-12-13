# projet SOA: Application e-commerce en micro service

## Microservice développé:

1) order
   1) Gestion des Client
      1) Création d'un client
      2) Modification des informations d'un client (ici le nom)
      3) Suppression d'un client
   2) Gestion des commande
      1) Création de nouvelle commande
         1) intéraction avec le service inventory pour vérifier le stock disponible pour un produit donnée
      2) Suppression de commandes
      3) récupération de commandes
2) discovery
   1) Joue le role de LoadBalancer pour les différents service de l'application
3) inventory
   1) Gestion du stock
      1) Ajout de produit
      2) Suppession de produit
      3) Update de la quantité de produit disponible
      4) Récupération d'un ou plusieurs produit
   2) Vérification du stock (Gestion du Restock)
      1) Création d'une table permettant d'enregistrer tous les produit en attente de restock suite à une commande d'un client n'ayant pu être satisfait en raison d'un nombre insuffisant dans le stock.
4) config
   1) Récupère la configuration de la base de donnée simuler avec SQLite (ici le nom du fichier .db) pour les service order et inventory

## Architecture GitDiagram du répertoire

[![Architecture diagram of anthony97480/projet_soa](https://gitdiagram.com/anthony97480/projet_soa/diagram.png)](https://gitdiagram.com/anthony97480/projet_soa?utm_source=readme&utm_medium=picture)