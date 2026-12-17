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

            GroupeVoyage gp = new GroupeVoyage();
            gp.init(nombrePersonnes);
            Menus.menuPrincipal(gp, sc);
            gp.calculSolutionNaive();
            System.out.println(gp.getSolutionNaive());
            Menus.menuEchanges(gp, sc);
            
            System.out.println("Solution automatique :\n" + gp.SolutionAuto(50));

        } else if (args.length == 1) {
            GroupeVoyageParser gpp = new GroupeVoyageParser(args[0]);
            try {
                GroupeVoyage gp = gpp.lectureFichier();
                gp.calculSolutionNaive();
                Menus.menuFichier(gpp, gp, sc);
                System.out.println("Solution automatique :\n" + gp.SolutionAuto(50));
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
