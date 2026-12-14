# projet SOA: Application e-commerce en micro service

## Microservice développé:

L’architecture développée contient 4 micro service:

1) Un service de découverte: Discovery Service
   1) Fonctionnalité:
      1) Joue le rôle de LoadBalancer pour les autres services.
      2) Permet de dire aux service de l’application comment se joindre entre eux (cela permet d’obtenir plus d’adaptabilité en cas de changement d'adresse IP ou de port sans avoir à modifier le code de chaque service)
   2) Interaction:
      1) Il enregistre chacun des services présents sur le réseau et leur attribue un nom.
      2) Communique avec tous les service présent dans l’application


2) Un service de configuration: Configuration Service
   1) Fonctionnalité:
      1) Récupère les configurations d’un ou plusieurs services dans un répertoire github.
      2) Redistribue cette configuration au service concerné. Dans notre situation, le service de configuration récupère et transmet à Order et Inventory l’adresse (le fichier .db à utiliser) des bases de données simulée avec SQLite.
   2) Interaction:
      1) Communique avec un répertoire github et avec les services Order et Inventory
      2) Communique avec le service de découverte (enregistrement auprès du service de découverte)


3) Un service de gestion du stock: Inventory Service
   1) Fonctionnalité:
      1) Inventaire:
         1) Ajout de nouveau produits
         2) Suppression d’un produit
         3) Modification de la quantité disponible pour un produit donnée
         4) Récupération des informations d’un produit
      2) Approvisionnement:
         1) Création d’une demande d’approvisionnement
         2) Suppression des demandes
         3) Récupération des différentes demande d'approvisionnement pour un produit de la base de donnée
   2) Interaction:
      1) Communique avec le service Order afin de réaliser une vérification du stock disponible et créer une demande d’approvisionnement en cas de stock insuffisant pour le produit considéré.
      2) Communique avec le service de découverte (enregistrement auprès du service de découverte)


4) Un service de gestion des commande client: Order Service
   1) Fonctionnalité:
      1) Client:
         1) Création d’un nouveau client
         2) Modification des information d’un client (nom)
         3) Suppression d’un client
         4) Récupération des information d’un client
      2) Commandes:
         1) Création d’une commande (accompagné d’une vérification du stock avec le service Inventory)
         2) Suppression d’une commande
         3) Update des information d’une commande (le nombre de produit désiré)
         4) Récupération des informations des commandes d’un client.
   2) Interaction:
      1) Communique avec le service Inventory afin de vérifier le stock disponible lors de la création d’une commande et ainsi lui donner le statut correspondant (Valide: stock suffisant / En_Attente: stock insuffisant)
      2) Communique avec le service de découverte (enregistrement auprès du service de découverte)


## Base de donnée local

 J’ai décidé de réaliser dans mon infrastructure des bases de données locales plutôt que de réaliser une base de données centralisée ou de réaliser un service permettant la gestion de base de données, afin de pouvoir conserver une certaine forme d’indépendance entre les différents services et pour des questions de sécurité. En effet plusieurs bases de données locales, permettent d’assurer que chaque service n’as accès qu’au information qui lui aies destinées et qu’il doit gérer, cela évite également la présence d’un point unique de défaillance, mais en contrepartie si un service à besoin d’une information connus uniquement d’un autre service, celui-ci devra la lui demander et donc il y a la possibilité d’une saturation du réseau par des requête entre les services.

J’ai donc choisi de réaliser des bases de données locales pour des questions de sécurité et d’indépendance des services.

## Architecture en micro service

![Architecture](SOA.drawio.png)

## Architecture GitDiagram du répertoire

[![Architecture diagram of anthony97480/projet_soa](https://gitdiagram.com/anthony97480/projet_soa/diagram.png)](https://gitdiagram.com/anthony97480/projet_soa?utm_source=readme&utm_medium=picture)