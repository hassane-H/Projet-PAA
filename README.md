# Projet-PAA

Projet de programmation avancée et application , les membres du groupe sont : HAJJI Hassane et ABDELMOUMENE Youcef du groupe de TP du jeudi 8h-11h.

### Lancement du programme
Pour executer le programme , il faut tout d'abord avoir un JDK , vérifiable avec la commande 'javac -version' .

Une fois ce prérequis validé , il faut compiler puis lancer le programme avec les commandes :

- Compilation :  'javac -d bin main/*.java'

Pour lancer , il suffit d'executer la commande ci-dessous : 

- Lancement : 'java -cp bin main.Main'

Cela s'explique par le fait que la methode main se trouve dans la classe 'Main' du package 'main'.

Pour lancer le programme avec un fichier texte en entrée contenant la description du groupe :

- Lancement avec fichier en entrée : 'java -cp bin main.Main cheminVersFichier/nomFichier.txt'

Vous avez également des fichiers textes déjà existant , contenu dans le dossier tests.
Excecution des scénarios tests :

Afin d'executer les scénarios tests , il faut commencer par compiler , comme précédemment , avec la commande 'javac -d bin main/*.java' .

Il faut ensuite utiliser un des fichiers .txt contenu dans le dossier 'tests' et executer la commande 'java -cp bin main.Main < tests/nomFichier.txt' .


### Fonctionnalitées correctement implémentés : 

* classe Personne : 
    - constructeur 
    - getters 
    - attribution d'une chambre 
    - ajout de ses preferences
    - ajout de personnes qu'elle n'aime pas 
    - affichage complet de ses informations ( toString())

* classe GroupeVoyage :
    - constructeur 
    - ajout d'une relation "aime pas" entre 2 personnes 
    - ajout des preferences d'une personne 
    - verification que chaque personne a ses preferences 
    - chercher une personne selon son nom 
    - calcul de la solution naïve ( selon l'algorithme de la description projet ) 
    - affichage et verification de l'occupation des chambres 
    - calcul de jalousie 
    - possibilité d'échanger les chambres de 2 personnes 

* classe GroupeVoyageException :
    - exception utilisée pour clarifier les erreurs provenant de notre classe GroupeVoyage

* classe GroupeVoyageParser : 

* classe GroupeVoyageParserException :

* classe Menus :

* classe MenusException :

* classe Main : 
    - Classe contenant la méthode main à executer


### Fonctionnalités manquantes ou présentant des problèmes :

Aucun problème connu pour cette partie