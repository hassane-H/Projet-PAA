package main;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (args.length == 0) {
            int nombrePersonnes;
            do {
                System.out.println(
                        "Entrez le nombre de personnes dans le groupe de voyage ( entre 1 et 26 inclu )");
                nombrePersonnes = Integer.parseInt(sc.nextLine().trim());
            } while (nombrePersonnes < 1 || nombrePersonnes > 26);
            try{
                GroupeVoyage gp = new GroupeVoyage();
                gp.init(nombrePersonnes);
                Menus.menuPrincipal(gp, sc);
                Affectation affectation = gp.solutionNaive();
                System.out.println(affectation.toString());
                Menus.menuEchanges(gp, sc, affectation);
            }catch(Exception e){
                System.out.println("erreur : " + e.getMessage());
            }

        } else if (args.length == 1) {
            GroupeVoyageParser gpp = new GroupeVoyageParser(args[0]);
            try {
                GroupeVoyage gp = gpp.lectureFichier();
                Affectation affectation = gp.solutionNaive();
                Menus.menuFichier(gpp, gp, sc, affectation);
                System.out.println("Solution automatique :\n" + gp.solutionAuto(50));
            } catch (Exception e) {
                System.out.println("erreur inconnue : " + e.getMessage());
            }
        } else {
            System.out.println("Erreur , trop d'arguments en entrée (" + args.length + ")");
        }
        System.out.println("Merci !");
        sc.close();
    }
}
