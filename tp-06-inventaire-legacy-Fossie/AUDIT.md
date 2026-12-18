
 2. Analyse de l'historique Git

Le dépôt contient plusieurs commits avec des messages peu explicites :

- init
- modifs
- fix
- fix 2
- final
- final VRAI
- wip
- taux
- ça marche ???

Ces messages rendent difficile la compréhension des modifications.

Action prévue : adopter une convention de messages de commit dans CONTRIBUTING.md.

3. Analyse des branches

Les branches identifiées sont :

- main : branche principale.
- arrondi : modification liée à l'arrondi.
- nouvelle-tva : modification du taux de TVA.
- test-marc : branche temporaire à examiner.

Les branches arrondi et nouvelle-tva nécessitent une fusion contrôlée car elles modifient une même zone du projet.
 4. Sécurité

Le fichier .env doit être recherché dans le dépôt et dans tout l'historique Git.

S'il contient des informations sensibles, il devra être retiré de tout l'historique avant publication.

Un fichier .env.example sans valeur secrète sera ajouté.

Si le dépôt avait déjà été public, il aurait fallu révoquer et renouveler les secrets exposés, puis vérifier les éventuelles utilisations frauduleuses.

 5. Améliorations prévues

- Nettoyer les fichiers inutiles.
- Retirer les secrets de l'historique.
- Ajouter un README.md.
- Ajouter un CONTRIBUTING.md.
- Ajouter un LICENSE.
- Ajouter un .gitignore.
- Ajouter un fichier .env.example.
- Organiser les contributions avec des Pull Requests.

6. Conclusion

Le dépôt nécessite une remise en état avant sa publication sur GitHub afin d'améliorer sa sécurité, sa lisibilité et sa maintenabilité.
8. Défauts confirmés après inspection

 8.1 Fichier .env

Le fichier `.env` est présent à la racine du dépôt. Il a été ajouté dans le commit `d44f996`.

Ce fichier peut contenir des informations sensibles, ce qui représente un risque de sécurité.

Action prévue : retirer le fichier `.env` de tout l'historique Git et ajouter une règle dans `.gitignore` pour empêcher son ajout futur.

8.2 Fichier target/Panier.class

Le fichier `target/Panier.class` est un fichier compilé Java présent dans le dépôt.

Les fichiers compilés sont générés automatiquement et n'ont pas besoin d'être versionnés avec le code source.

Action prévue : ajouter le dossier `target/` dans `.gitignore`.

8.3 Fichier src/Panier.java.bak

Le fichier `src/Panier.java.bak` est une copie de sauvegarde du fichier source `Panier.java`.

Sa présence peut créer de la confusion lors de la maintenance du projet.

Action prévue : supprimer ce fichier du dépôt.

8.4 Fichier AUDIT.md

Le fichier `AUDIT.md` a été créé, mais il n'est pas encore suivi par Git.

La documentation ne sera donc pas présente dans l'historique du dépôt tant qu'elle n'aura pas été ajoutée et commitée.

Action prévue : ajouter ce fichier au prochain commit.

8.5 Fichier journal.md

Le fichier `journal.md` a également été créé, mais il n'est pas encore suivi par Git.

Il est pourtant nécessaire pour conserver une trace des étapes réalisées pendant le TP.

Action prévue : ajouter ce fichier au prochain commit.

9. Analyse de l'historique du secret

La commande `git log --all --name-status -- .env` a révélé que le fichier `.env` a été ajouté dans le commit `d44f996`.

Une simple suppression du fichier ne suffirait pas, car il resterait accessible dans les anciens commits de l'historique Git.

La solution retenue est d'utiliser `git-filter-repo` pour retirer `.env` de toutes les branches et de tout l'historique avant la publication du dépôt sur GitHub.

Un fichier `.env.example` sans aucune valeur secrète sera ensuite créé afin de fournir un modèle de configuration.

10. Sécurité si le dépôt avait déjà été public

Si le dépôt avait déjà été publié sur GitHub, des mesures supplémentaires auraient été nécessaires :

- Révoquer immédiatement les secrets exposés.
- Générer de nouveaux identifiants pour remplacer les anciens.
- Vérifier les accès et rechercher d'éventuelles utilisations suspectes.
- Informer les personnes concernées par cette exposition.
- Considérer que les anciens clones et copies du dépôt peuvent toujours contenir les secrets, même après la réécriture de l'historique.

Il aurait donc fallu sécuriser les accès avant de procéder au nettoyage de l'historique.