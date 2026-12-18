 Inventaire Legacy

 Présentation

Ce projet Java permet de gérer un panier et un stock de produits.

 Fonctionnalités

 Panier
- Ajouter des articles avec un prix hors taxes strictement positif.
- Définir un taux de TVA configurable.
- Calculer le total toutes taxes comprises (TTC).

 Stock
- Ajouter des quantités au stock.
- Retirer des quantités du stock.
- Refuser les quantités nulles ou négatives.
- Empêcher les sorties supérieures à la quantité disponible.

Prérequis

- Java JDK installé.

Compilation

Depuis la racine du projet, exécuter :

bash
javac src/*.java

 Exécution du panier

bash
java -cp src Panier

 Exécution des tests du stock

bash
java -cp src StockTest


 Structure du projet

- `src/Panier.java` : gestion du panier et calcul du total TTC.
- `src/Stock.java` : gestion des quantités en stock.
- `src/StockTest.java` : tests du fonctionnement du stock.
- `.gitignore` : exclusion des fichiers temporaires et sensibles.