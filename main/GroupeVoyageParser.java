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

    /**
     * getteur 
     * @return le groupe de voyage gp
     */
    public GroupeVoyage getGroupeVoyage(){
        return gp;
    }

    /**
     * getteur 
     * @return le chemin associé au fichier d'entrée
     */
    public String getChemin(){
        return chemin;
    }

    /**
     * permet d'obtenir les arguments d'une ligne du fichier texte d'entrée
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
     * @return les arguments de la ligne sous forme de liste de chaine de caractères
     * @throws GroupeVoyageParserException
     */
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
     * permet d'ajouter une personne au groupe de voyage
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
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
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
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
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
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

    /**
     * Ajoute les préférences d'une personne
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
     * @throws GroupeVoyageParserException
     * @throws GroupeVoyageException
     */
    public void ajoutPreferences(String ligne , int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != gp.getTailleGroupePersonnes() + 1){
            throw new GroupeVoyageParserException("Erreur sur le nombres d'arguments à la ligne "+numLigne+" du fichier");
        }
        String[] prefs = new String[arguments.length-1];
        for ( int i = 1; i < arguments.length; i++){
            prefs[i-1] = arguments[i];
        }

        Personne p = gp.getUnePersonne(arguments[0]);
        gp.ajouterPreferences(p, prefs);
    }

    /**
     * Permet de lire le fichier en entrée et de créer le groupe de voyage selon son contenu 
     * @return le groupe de voyage 
     * @throws IOException
     * @throws GroupeVoyageException
     * @throws GroupeVoyageParserException
     */
    public GroupeVoyage lectureFichier() throws IOException, GroupeVoyageException, GroupeVoyageParserException{
        try ( BufferedReader bReader = new BufferedReader(new FileReader(chemin) ) ){
            String ligne = null;
            int numLigne = 0;
            while ((ligne = bReader.readLine()) != null ){
                numLigne++;
                if ( ligne.startsWith("personne(")){
                    ajoutPersonne(ligne, numLigne);
                }
                else if ( ligne.startsWith("chambre(")){
                    ajoutChambre(ligne, numLigne);
                }
                else if ( ligne.startsWith("deteste(")){
                    ajoutDeteste(ligne, numLigne);
                }
                else if ( ligne.startsWith("preferences(")){
                    ajoutPreferences(ligne, numLigne);
                }
                else {
                    throw new GroupeVoyageParserException("Format de fichier incorrect à la ligne "+ numLigne);
                }
            } 
        }
        return gp;
    }

    /**
     * Permet de sauvegarder les informations sous forme d'un fichier texte
     * dans le même dossier que le fichier d'entrée
     * @param output le nom du fichier de sortie 
     * @throws IOException
     */
    public void sauvegarderSolution(String output) throws IOException{
        if ( ("tests/"+output).equals(chemin)){
            throw new IOException("erreur, nom de fichier de sortie égal au nom du fichier d'entrée");
        }
        try(BufferedWriter bWriter = new BufferedWriter(new FileWriter("tests/"+output))){
            bWriter.write("--------------Affectation actuelle--------------\n");
            //écriture de toutes les personnes
            for (Personne p : gp.getGroupePersonnes()){
                bWriter.write("personne(");
                bWriter.write(p.getNom());
                bWriter.write(").\n");
            }
            //écriture de toutes les chambres
            for ( String chambre : gp.getChambres()){
                bWriter.write("chambre(");
                bWriter.write(chambre);
                bWriter.write(").\n");
            }
            //écriture des personnes qui se detestent
            for ( Personne p : gp.getGroupePersonnes()){
                // si la personne en deteste d'autres et si cette personne n'a pas déjà été écrite 
                if ( !p.getAimePas().isEmpty()){
                    for (Personne deteste : p.getAimePas()) {
                        if (p.getNom().compareToIgnoreCase(deteste.getNom()) < 0) {
                            bWriter.write("deteste(" + p.getNom() + "," + deteste.getNom() + ").\n");
                        }
                    }
                }
            }
            //écriture des préférences
            for ( Personne p : gp.getGroupePersonnes()){
                bWriter.write("preference(");
                bWriter.write(p.getNom()+",");
                bWriter.write(String.join(",",p.getPreferences()));
                bWriter.write(").\n");
            }

            bWriter.write("--------------Solution proposée--------------\n");
            bWriter.write(gp.getSolutionNaive());
            bWriter.write("--------------score jalousie--------------\n" + gp.scoreJalousie() );
        
        }
    }
}
