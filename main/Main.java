package main;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

class Main{

    
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        
        
        if ( args.length == 0){
            int n;
            do {
                System.out.println("Entrez le nombre de personnes dans le groupe de voyage ( entre 1 et 26 inclu )");
                n = Integer.parseInt(sc.nextLine().trim());
            }while ( n < 1 || n > 26);

            GroupeVoyage gp = new GroupeVoyage();
            gp.init(n);
            int choixBloc1 = 0;
            boolean finBoucle1 = false;

            //bloc 1 
            while ( !finBoucle1){
                try{
                    System.out.println("Tapez : ");
                    System.out.println("0) afficher les personnes");
                    System.out.println("1) ajouter une relation entre 2 personnes");
                    System.out.println("2) Ajouter les préférences d'une personne");
                    System.out.println("3) Attribuer les chambres");
                    choixBloc1 = Integer.parseInt(sc.nextLine().trim());
                    
                    if ( choixBloc1 == 0){ // afficher les personnes 
                        System.out.println(gp.toString());
                    }


                    else if ( choixBloc1 == 1 ){      // ajouter une relation entre 2 personnes
                        System.out.println("Entrez le nom de la 1ere Personne");
                        String nomPR1 = sc.nextLine().trim();
                        Personne pR1 = gp.getUnePersonne(nomPR1);

                        System.out.println("Entrez le nom de la 2eme Personne");
                        String nomPR2 = sc.nextLine().trim();
                        Personne pR2 = gp.getUnePersonne(nomPR2);
                    

                        gp.ajouterRelation(pR1, pR2);

                        if ( gp.getTailleGroupePersonnes() < 2){
                            throw new GroupeVoyageException("Il faut au moins 2 personnes pour ajouter une relation");
                        }
                    }



                    else if ( choixBloc1 == 2){  // ajouter preferences d'une personne
                        
                        System.out.println("Nom suivi des numéros de chambre (ex : A 1 2 3) : ");
                        String[] mots = sc.nextLine().trim().split("\\s+");

                        if (mots.length < 2) {
                            throw new GroupeVoyageException("Il faut un nom suivi des numéros de chambre.");
                        }

                        String[] prefs = new String[mots.length - 1];
                        for (int i = 1; i < mots.length; i++) {
                            prefs[i - 1] = mots[i];                            
                        }


                        Personne personnePreference = gp.getUnePersonne(mots[0]);
                        gp.ajouterPreferences( personnePreference, prefs);

                    }


                    else if  (choixBloc1 == 3){
                        // vérification de l'initialisation des préférences de tous
                        finBoucle1 = gp.verifierInitialisation();
                    }



                    else{
                        System.out.println("entrez un nombre entre 0 et 3 selon ce que vous voulez faire");
                    }
                }catch(GroupeVoyageException gve){
                    System.out.println("erreur groupe voyage : " + gve.getMessage());
                }catch(NumberFormatException nfe){
                    System.out.println("erreur de saisie non numérique, entrez un entier ( " + nfe.getMessage() + ")");
                }catch(Exception e){
                    System.out.println("erreur inconnue : " + e.getMessage());
                    }
                }
                gp.calculSolutionNaive();
                System.out.println(gp.getSolutionNaive());

            int choixBloc2 = 0;
            boolean finBoucle2 = false;

            //bloc 2 
            while ( !finBoucle2){
                try{
                    System.out.println("Tapez : ");
                    System.out.println("0) afficher les personnes");
                    System.out.println("1) échanger les chambres de 2 personnes");
                    System.out.println("2) Calculer le nombre de personnes jalouses");
                    System.out.println("3) Fin.");
                    choixBloc2 = Integer.parseInt(sc.nextLine().trim());
                    
                    if ( choixBloc2 == 0){ // afficher les personnes 
                        System.out.println(gp.toString());
                    }


                    else if ( choixBloc2 == 1 ){      // échanger les chambres de 2 personnes
                        if ( gp.getTailleGroupePersonnes() < 2){
                            throw new GroupeVoyageException("Il faut au moins 2 personnes pour échanger les chambres");
                        }
                        System.out.println("Entrer les deux personnes dont vous voulez échanger les chambres ( ex : A B ) : ");

                        String entreeUtilisateur2 = sc.nextLine();

                        String[] elements2 = entreeUtilisateur2.trim().split("\\s+"); // elements est sous forme ["A", "B"]
                        if (elements2.length != 2) {
                            throw new GroupeVoyageException("Il faut écrire le nom de 2 personnes ( exemple : A B )");
                        }
                        // On échange les chambres
                        gp.echangerChambres(gp.getUnePersonne(elements2[0]) , gp.getUnePersonne(elements2[1])); 
                        

                        
                    }



                    else if ( choixBloc2 == 2){  // calculer le score de jalousie
                        
                        int scoreJalousie = gp.scoreJalousie();
                        System.out.println("Le score de jalousie est : " + scoreJalousie);

                    }


                    else if  (choixBloc2 == 3){
                        finBoucle2 = true;
                    }



                    else{
                        System.out.println("entrez un nombre entre 0 et 3 selon ce que vous voulez faire");
                    }

                }catch(GroupeVoyageException gve){
                    System.out.println("erreur : " + gve.getMessage());
                }catch(NumberFormatException nfe){
                    System.out.println("erreur format nombre : " + nfe.getMessage() );
                }catch(Exception e){
                    System.out.println("erreur inconnue : " + e.getMessage());
                }

                System.out.println(gp.getSolutionNaive());
                System.out.println("Merci !");
            sc.close();
            }
            
            
        }
        else if ( args.length == 1){

            int choixBloc3 = 0;
            boolean finBoucle3 = false;
            GroupeVoyageParser gpp = new GroupeVoyageParser(args[0]);
            try{
                GroupeVoyage gp = gpp.lectureFichier();
                boolean estResolu = false;
                int scoreJalousie = -1;
                while ( !finBoucle3){
                try{
                    System.out.println("Tapez");
                    System.out.println("1) afficher l'affectation actuelle");
                    System.out.println("2) Résolution automatique");
                    System.out.println("3) Sauvegarder la solution actuelle");
                    System.out.println("4) fin.");
                    choixBloc3 = Integer.parseInt(sc.nextLine());

                    if ( choixBloc3 == 1){
                        System.out.println( gp.toString() );
                        if ( estResolu ){
                            System.out.println(" coût : " + scoreJalousie);
                        }
                    }

                    else if ( choixBloc3 == 2){
                        gp.calculSolutionNaive();
                        System.out.println( gp.getSolutionNaive() );
                        System.out.println( "score jalousie : " + gp.toString() );
                    }

                    else if (choixBloc3 == 3){
                        if (!estResolu){
                            System.out.println("Attention , vous n'avez pas choisi 'résolution automatique' , le resultat enregistré est donc nul ");
                        }
                        String output = "tests/resultat.txt";
                        gpp.sauvegarderSolution(output);
                    }

                    else if ( choixBloc3 == 4){
                        finBoucle3 = true;
                    }

                    else{
                            System.out.println("entrez un nombre entre 1 et 4 selon ce que vous voulez faire");
                    }
                }catch(IOException ioe){
                    System.out.println("erreur lecture fichier : " + ioe.getMessage());
                }catch(NumberFormatException nfe){
                    System.out.println("erreur , entrez un nombre et non pas des caractères (debug : " + nfe.getMessage()+")");
                }catch(Exception e){
                    System.out.println("erreur : " + e.getMessage() );
                }
            }
        }catch(Exception e){
            System.out.println("erreur inconnue : " + e.getMessage());
        }        
        System.out.println("Merci !");
        sc.close();
        }
        else{
            System.out.println("Erreur , trop d'arguments en entrée ("+args.length+")" );
        }
    }
}