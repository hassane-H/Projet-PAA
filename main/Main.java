package main;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

class Main {
    /**
     * 
     * @param args potentiel fichier d'entrée pour le mode fichier
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (args.length == 0) {
            int nombrePersonnes;
            do {
                System.out.println("\n -------------------------------------------------------------------------------------------------------------");
                System.out.println("\tEntrez le nombre de personnes dans le groupe de voyage (entre 1 et 26 inclus)");
                System.out.println(" -------------------------------------------------------------------------------------------------------------\n");
                nombrePersonnes = Integer.parseInt(sc.nextLine().trim());
            } while (nombrePersonnes < 1 || nombrePersonnes > 26);
            try{
                GroupeVoyage gp = new GroupeVoyage();
                gp.init(nombrePersonnes);
                Menus.menuPrincipal(gp, sc);
                Affectation affectation = gp.solutionNaive();
                System.out.println("\n ==============================================================================================================");
                System.out.println("\tSolution naïve : ");
                System.out.println(affectation.toString());
                System.out.println(" ==============================================================================================================\n");
                Menus.menuEchanges(gp, sc, affectation);
            }catch(AffectationException ae){
                System.out.println(ae.getMessage());
            }

        } else if (args.length == 1) {
            GroupeVoyageParser gpp = new GroupeVoyageParser(args[0]);
            try {
                GroupeVoyage gp = gpp.lectureFichier();
                Affectation affectation = gp.solutionNaive();
                Menus.menuFichier(gpp, gp, sc, affectation);
            } catch(FileNotFoundException fnfe ){
                System.out.println("erreur fichier " + args[0] + " est introuvable");
            }catch(IOException ioe){
                System.out.println("impossible de lire/écrire le fichier " + args[0]);
            }catch(GroupeVoyageException gve ){
                System.out.println(gve.getMessage());
            } catch(GroupeVoyageParserException gvpe ){
                System.out.println(gvpe.getMessage());
            } catch(AffectationException ae){
                System.out.println(ae.getMessage());
            }
        } else {
            System.out.println("Erreur , trop d'arguments en entrée (" + args.length + ")");
        }
        System.out.println("Merci !");
        sc.close();
    }
}
