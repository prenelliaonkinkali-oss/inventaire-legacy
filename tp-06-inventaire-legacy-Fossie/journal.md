 J3 : Résolution du conflit entre arrondi et nouvelle TVA

La fusion des branches `arrondi` et `nouvelle-tva` a provoqué un conflit dans `src/Panier.java`, car les deux branches modifiaient la méthode `totalTtc()`.

La branche `arrondi` apportait l'arrondi du montant TTC à deux décimales. La branche `nouvelle-tva` introduisait un taux de TVA de 5,5 %.

J'ai choisi de combiner les deux modifications : conserver le taux de TVA de 5,5 % et arrondir le résultat à deux décimales.

Après résolution, la compilation et l'exécution du programme ont réussi. Pour 10 € et 5,50 € HT, le programme affiche 16,35 € TTC.


 Approfondissement :Test de nettoyage avec git-filter-repo

J'ai créé un clone indépendant nommé `essai` avec la commande
`git clone --no-local`.

J'ai installé et utilisé git-filter-repo pour retirer de l'historique
les chemins `.env`, `src/Panier.java.bak` et `target/Panier.class`.

Le nettoyage a traité 18 commits et s'est terminé correctement.
La vérification avec `git log --all --full-history` ne renvoie
aucun résultat pour ces trois chemins.

Le dépôt original a été conservé intact. Le nettoyage a été réalisé
uniquement dans le clone `essai`.