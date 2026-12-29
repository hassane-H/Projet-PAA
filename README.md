# Projet-PAA

- Projet de programmation avancée et application 
- les membres du groupe sont : HAJJI Hassane et ABDELMOUMENE Youcef 
- groupe de TP du jeudi 8h-11h.

## Compilation et lancement du programme

Pour executer le programme , il faut tout d'abord avoir un JDK , vérifiable avec la commande 'javac -version' .

Une fois ce prérequis validé , il faut compiler puis lancer le programme avec les commandes ( à réaliser depuis la racine du projet ) 

- Compilation :  'javac -d bin main/*.java'

Pour lancer , il suffit d'executer la commande ci-dessous : 

- Lancement , il y a 3 'modes' de lancement :

1) 'java -cp bin main.Main'

Pour lancer en mode manuel , c'est-à-dire entrer les valeurs a la main sur le terminal.

Cela s'explique par le fait que la methode main se trouve dans la classe 'Main' du package 'main'.

Pour lancer le programme avec un fichier texte en entrée contenant la description du groupe :

2) 'java -cp bin main.Main cheminVersFichier/nomFichier.txt'

Pour lancer en mode fichier , c'est-à-dire ajouter un fichier texte en entrée qui contient les informations nécéssaire à la création du groupe de voyage.

3) Fichiers tests : 

Des fichiers texte sont disponibles dans le dossier 'tests/' pour tester le mode fichier : 46 fichiers d'erreurs ('tests/erreurs/', un par erreur) et deux fichiers valides, 'scenarioCoursPt2.txt' (l'exemple du cours, partie 2) et 'test_valide.txt' (un groupe plus grand). Pour les lancer : 'java -cp bin main.Main tests/erreurs/nomFichier.txt'.

Pour le mode manuel, le fichier 'tests/scenarioCoursPt1.txt' contient toutes les saisies de l'exemple du cours, partie 1. Pour le lancer : 'java -cp bin main.Main < tests/scenarioCoursPt1.txt' (PowerShell : 'Get-Content tests\scenarioCoursPt1.txt | java -cp bin main.Main').



## Utilisation

* En mode manuel , vous créez tout d'abord votre groupe de voyage en plusieurs etapes :
    - en choisissant la taille du groupe ( entre 1 et 26 ) et chaque personne aura comme nom une lettre de l'alphabet.
    - en ajoutant des relations 'aime pas' entre 2 personnes ( facultatif ) .
    - en ajoutant les préférences de chacun ( obligatoire pour passer à l'étape suivante ) .

    à chaque choix vous pouvez également afficher votre groupe.

    Une fois cela fait , une solution dite 'naïve' vous sera proposé , vous aurez ensuite le choix entre :
    - afficher l'affectation actuelle
    - calculer le coût de l'affecation ( ie le nombre de personnes jalouses ) 
    - echanger la chambre de 2 personnes 
    - terminer le programme

* En mode fichier , le format du fichier en entrée doit être respecté afin de ne pas avoir d'erreur de lecture ( voir cours du projet partie 2 et la partie 'format du fichier d'entree' ) 

    Une fois le fichier correctement lu , vous avez le choix entre :
    - afficher l'affectation actuelle 
    - résoudre grâce à notre algorithme
    - sauvegarder la solution dans un fichier 
    - terminer le programme

    * fonctionnement de notre algorithme :
    ( a trouver dans la classe GroupeVoyage , methode solutionAuto(int k) )

    l'algorithme que nous avons implémenté se base sur celui présenté dans le cours partie2 . 
    Cependant, nous avons décidé de l'améliorer :
    - On a ajouté une première boucle qui n'echange les chambres que des personnes qui ne s'aiment pas
    - Une fois que le coût stagne 2 fois de suite , on passe à la 2eme boucle.
    - Dans cette 2ème boucle ( de taille k * tailleGroupeVoyage² ) on échange au hasard 2 personnes et on garde la nouvelle affectation si le coût est inférieur ou égal. 
    
    - La première boucle permet de vite baisser le coût au début car le coût correspond au nombres de personnes jalouses
    - Une fois que le score stagne , il faut également tester des échanges aléatoires comme présenté dans l'algorithme du cours
    - Le choix de la taille de la 2eme boucle s'explique par le fait que le nombre d'échanges possible d'un groupe de taille n = n(n-1)/2 et est donc proportionnel au carré de la taille du groupe.
    - Enfin , le choix de garder les affectations ayant le même coût permet de trouver de nouvelles affectations pouvant descendre, car un cout peut etre réduit après 2 échanges 



## Format du fichier d'entrée :

En plus du format présenté dans le sujet du projet partie 2 , nous avons d'autres prérequis à respecter qui sont les suivant :

* ce qui est toléré :
    - les espaces en debut et en fin de ligne , également dans les arguments entre les virgules

* ce qui n'est pas toléré ( ce qui lèvera une exception ):
    - les lignes vides ou contenant uniquement des espaces.
    - les caractères autres que les lettres et les chiffres sont refusés pour le nom des personnes et des chambres


## Sauvegarde en mode fichier

En mode fichier , vous avez la possibilité de sauvegarder la solution , il sera sous la forme du fichier d'entrée , avec pour chaque personne une ligne 'affectation(nom_personne, nom_chambre)' .

Si vous choisissez de sauvegarder la solution , vous devriez entrer le nom du fichier sans le .txt ( qui doit etre différent du nom du fichier d'entré ) , il sera ensuite sauvegarder dans le dossier tests/ 



## Fonctionnalités correctement implémentés : 

* classe Personne : 
    - constructeur 
    - getters 
    - ajout de ses preferences
    - ajout de personnes qu'elle n'aime pas 
    - affichage complet de ses informations ( toString())

* classe GroupeVoyage :
    - constructeur 
    - ajout des preferences d'une personne
    - ajout d'une relation "aime pas" entre 2 personnes
    - verification que chaque personne a ses preferences 
    - chercher une personne selon son nom 
    - calcul de la solution naïve ( selon l'algorithme de la description projet ) 
    - calcul d'une solution optimisée
    - calcul de jalousie 
    - possibilité d'échanger les chambres de 2 personnes 

* classe GroupeVoyageException :
    - exception utilisée pour clarifier les erreurs provenant de notre classe GroupeVoyage

* classe GroupeVoyageParser : 
    - gère le groupe de voyage écrit dans un fichier en entrée

* classe GroupeVoyageParserException :
    - exception utilisée pour clarifier les erreurs provenant de notre classe GroupeVoyageParser

* classe Affectation :
    - affichage et verification de l'occupation des chambres 
    - gère les affectations 
    
* classe AffectationException :
    - exception utilisée pour clarifier les erreurs provenant de notre classe Affectation

* classe Menus :
    - gère les differents menus

* classe Main : 
    - Classe contenant la méthode main à executer

La majorité des fonctionnalités sont fonctionnels , le programme se lance et s'arrete sans soucis, le mode manuel et le mode fichier sont bien définis et les tests dans tests/erreurs du mode fichier sont tous relevés sans crash soudain du programme.


## Fonctionnalités manquantes ou présentant des problèmes :

- Lors de la sauvegarde , l'écrasement d'un fichier reste possible 
- Les noms de personnes et de chambres contenant un '_' sont refusés , l'exemple présenté dans le cours de la partie 2 ne peut donc pas etre directement testé sur notre programme .
- L'ajout de la classe Affectation au début de la partie 2 a créé de la confusion entre les methodes et les classes ( notamment l'attribut chambre de Personne et ses methodes ), il y a donc certaines methodes inutilisées mais toujours présentes dans le code.