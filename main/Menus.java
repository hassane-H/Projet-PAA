package main;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Menus {
    /**
     * Affiche le menu principal et permet l'ajout d'une relation entre deux personnes et des préférences d'une personne.
     * @param gp Le groupe de voyage
     * @param sc Le scanner pour la saisie utilisateur
     */
    public static void menuPrincipal(GroupeVoyage gp, Scanner sc) {
        boolean terminer = false;

        while (!terminer) {
            try {
                System.out.println("Tapez : ");
                System.out.println("0) afficher les personnes");
                System.out.println("1) ajouter une relation entre 2 personnes");
                System.out.println("2) Ajouter les préférences d'une personne");
                System.out.println("3) Attribuer les chambres");
                int choix = Integer.parseInt(sc.nextLine().trim());

                if (choix == 0) {
                    System.out.println(gp);
                } else if (choix == 1) {
                    if (gp.getTailleGroupePersonnes() < 2) {
                        throw new GroupeVoyageException(
                                "Il faut au moins 2 personnes pour ajouter une relation");
                    }

                    System.out.println("Entrez le nom de la 1ere Personne");
                    Personne personne1 = gp.getUnePersonne(sc.nextLine().trim());
                    System.out.println("Entrez le nom de la 2eme Personne");
                    Personne personne2 = gp.getUnePersonne(sc.nextLine().trim());
                    gp.ajouterRelation(personne1, personne2);
                } else if (choix == 2) {
                    System.out.println("Nom suivi des numéros de chambre (ex : A 1 2 3) : ");
                    String[] mots = sc.nextLine().trim().split("\\s+");
                    if (mots.length < 2) {
                        throw new GroupeVoyageException(
                                "Il faut un nom suivi des numéros de chambre.");
                    }

                    String[] preferences = new String[mots.length - 1];
                    System.arraycopy(mots, 1, preferences, 0, preferences.length);
                    gp.ajouterPreferences(gp.getUnePersonne(mots[0]), preferences);
                } else if (choix == 3) {
                    gp.verifierInitialisation();
                    terminer = true;
                } else {
                    System.out.println("entrez un nombre entre 0 et 3 selon ce que vous voulez faire");
                }
            } catch (GroupeVoyageException e) {
                System.out.println("erreur groupe voyage : " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("erreur de saisie non numérique, entrez un entier ( "
                        + e.getMessage() + ")");
            }
        }
    }

    /**
     * Affiche le menu pour gérer les échanges de chambres et le calcul du score de jalousie.
     * @param gp Le groupe de voyage
     * @param sc Le scanner pour la saisie utilisateur
     * @param aff affectation actuelle des chambres
     */

    public static void menuEchanges(GroupeVoyage gp, Scanner sc, Affectation aff) {
        boolean terminer = false;

        while (!terminer) {
            try {
                System.out.println("Tapez : ");
                System.out.println("0) afficher l'affectation");
                System.out.println("1) échanger les chambres de 2 personnes");
                System.out.println("2) Calculer le nombre de personnes jalouses");
                System.out.println("3) Fin.");
                int choix = Integer.parseInt(sc.nextLine().trim());

                if (choix == 0) {
                    System.out.println(aff);
                }
                else if (choix == 1) {
                    if (gp.getTailleGroupePersonnes() < 2) {
                        throw new GroupeVoyageException(
                                "Il faut au moins 2 personnes pour échanger les chambres");
                    }
                    System.out.println(
                            "Entrer les deux personnes dont vous voulez échanger les chambres ( ex : A B ) : ");
                    String[] personnes = sc.nextLine().trim().split("\\s+");
                    if (personnes.length != 2) {
                        throw new GroupeVoyageException(
                                "Il faut écrire le nom de 2 personnes ( exemple : A B )");
                    }
                    Personne p1 = gp.getUnePersonne(personnes[0]);
                    Personne p2 = gp.getUnePersonne(personnes[1]);
                    aff.echanger(p1, p2);
                } else if (choix == 2) {
                    System.out.println("Le score de jalousie est : " + gp.scoreJalousie(aff));
                } else if (choix == 3) {
                    terminer = true;
                } else {
                    System.out.println("entrez un nombre entre 0 et 3 selon ce que vous voulez faire");
                }
            } catch (GroupeVoyageException e) {
                System.out.println("erreur : " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("erreur format nombre : " + e.getMessage());
            }catch(AffectationException ae){
                System.out.println("erreur affectation : " + ae.getMessage());
            }
        }
    }

    /**
     * Affiche le menu qui permet de gérer le fichier en entrée
     * @param parser represente le fichier d'entrée avec son groupe associé
     * @param gp Le groupe de voyage 
     * @param sc Le scanner pour la saisie utilisateur
     * @param aff affectation actuelle des chambres
     */
    public static void menuFichier(GroupeVoyageParser parser, GroupeVoyage gp, Scanner sc, Affectation aff) {
        boolean terminer = false;

        while (!terminer) {
            String output = null;
            try {
                System.out.println("Tapez");
                System.out.println("1) afficher l'affectation actuelle");
                System.out.println("2) Résolution automatique");
                System.out.println("3) Sauvegarder la solution actuelle");
                System.out.println("4) fin.");
                
                int choix = Integer.parseInt(sc.nextLine().trim());
                if (choix == 1) {
                    System.out.println(aff.toString());
                    System.out.println("coût : " + gp.scoreJalousie(aff));
                } else if (choix == 2) {
                    Affectation affect = gp.solutionAuto(50);
                    if ( gp.scoreJalousie(affect) < gp.scoreJalousie(aff))
                        aff = affect;
                    System.out.println("coût : " + gp.scoreJalousie(aff));
                } else if (choix == 3) {
                    System.out.println("nom du fichier de sortie ( sans le .txt ) : ");
                    output = sc.nextLine() + ".txt";
                    parser.sauvegarderSolution(output, aff);
                    System.out.println("sauvegardé avec succès");
                } else if (choix == 4) {
                    terminer = true;
                } else {
                    System.out.println("entrez un nombre entre 1 et 4 selon ce que vous voulez faire");
                }
            }catch(FileNotFoundException fnfe){
                System.out.println("le fichier " + output + "est introuvable");
            } catch (IOException e) {
                System.out.println("erreur lecture fichier : " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("erreur , entrez un nombre et non pas des caractères (debug : "
                        + e.getMessage() + ")");
            } catch( AffectationException ae ){
                System.out.println("erreur affectation : " + ae.getMessage());
            }
        }
    }
}
