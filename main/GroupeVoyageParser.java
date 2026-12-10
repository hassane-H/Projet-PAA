package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GroupeVoyageParser {
    // lire le fichier .txt et en sortir les infos
    private GroupeVoyage gp;
    private String chemin;

    public GroupeVoyageParser(String chemin){
        this.chemin = chemin;
        this.gp = new GroupeVoyage();
    }

    public String getAffectationActuelle(){
        return gp.toString();
    }

    public String getResolutionAutomatique(){
        gp.calculSolutionNaive();
        return gp.getSolutionNaive();
    }

    public int getScoreJalousie(){
        return gp.scoreJalousie();
    }

    

    private String[] getArguments(String ligne, int numLigne) throws GroupeVoyageParserException{
        if ( !ligne.endsWith(".")){
            throw new GroupeVoyageParserException("Erreur , un . a la fin manquant la ligne "+numLigne);
        }

        int indexDeb = ligne.indexOf("(");
        int indexFin = ligne.indexOf(")");
        String[] arguments = ligne.substring(indexDeb+1, indexFin).split(",");  // on garde seulement ce qui est dans la parenthèse de la ligne du fichier , et on crée un tableau contenant chaque arguments
        return arguments;
    }

    /**
     * 
     * @param ligne
     * @param numLigne
     * @throws GroupeVoyageParserException
     */
    public void ajoutPersonne(String ligne, int numLigne) throws GroupeVoyageParserException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != 1){
            throw new GroupeVoyageParserException("erreur nombre arguments pour initialiser une personne");
        }
        gp.ajoutPersonne(new Personne(arguments[0]));
    }

    /**
     * ajoute une chambre 
     * @param ligne
     * @param numLigne
     * @throws GroupeVoyageParserException
     * @throws GroupeVoyageException
     */
    public void ajoutChambre(String ligne , int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != 1){
            throw new GroupeVoyageParserException("erreur nombre arguments pour initialiser une chambre ( 1 attendu , "+arguments.length+" recus )");
        }
        gp.ajoutChambre(arguments[0]);
    }

    /**
     * Ajoute une relation deteste entre 2 personnes 
     * @param ligne
     * @param numLigne
     * @throws GroupeVoyageParserException
     */
    public void ajoutDeteste(String ligne, int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != 2){
            throw new GroupeVoyageParserException("erreur sur le nombre d'arguments à la ligne "+numLigne+" du fichier ");
        }
        Personne p1 = gp.getUnePersonne(arguments[0]);
        Personne p2 = gp.getUnePersonne(arguments[1]);
        gp.ajouterRelation(p1, p2);
    }

    public void ajoutPreferences(String ligne , int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != gp.getGroupePersonnes().size() + 1){
            throw new GroupeVoyageParserException("Erreur sur le nombres d'arguments à la ligne "+numLigne+" du fichier");
        }
        String[] prefs = new String[arguments.length-1];
        for ( int i = 1; i < arguments.length; i++){
            prefs[i-1] = arguments[i];
        }

        Personne p = gp.getUnePersonne(arguments[0]);
        gp.ajouterPreferences(p, prefs);
    }

    public GroupeVoyage lectureFichier() throws IOException, GroupeVoyageException, GroupeVoyageParserException{
        try ( BufferedReader bReader = new BufferedReader(new FileReader(chemin) ) ){
            String ligne = null;
            int numLigne = 0;
            while ((ligne = bReader.readLine()) != null ){
                ligne.trim();
                numLigne++;
                if ( ligne.startsWith("personne")){
                    ajoutPersonne(ligne, numLigne);
                }
                else if ( ligne.startsWith("chambre")){
                    ajoutChambre(ligne, numLigne);
                }
                else if ( ligne.startsWith("deteste")){
                    ajoutDeteste(ligne, numLigne);
                }
                else if ( ligne.startsWith("preferences")){
                    ajoutPreferences(ligne, numLigne);
                }
                else {
                    throw new GroupeVoyageParserException("Format de fichier incorrect à la ligne "+ numLigne);
                }
            } 
        }
        return gp;
    }

    public void sauvegarderSolution(String output){

        try(BufferedWriter bWriter = new BufferedWriter(new FileWriter(output))){
            bWriter.write(gp.toString());
            bWriter.write("--------------Solution proposée--------------\n");
            gp.calculSolutionNaive();
            bWriter.write(gp.getSolutionNaive());
            bWriter.write("--------------score jalousie--------------\n" + getScoreJalousie());
        }catch(IOException ioe){
            System.out.println("Erreur d'écriture fichier , fichier output : " + output + " | " + ioe.getMessage() );
        }
    }
}
