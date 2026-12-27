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
        if ( !ligne.endsWith(".")){ // exception si un point est manquant dans cette ligne
            throw new GroupeVoyageParserException(" '"+ ligne + "' " + "Erreur , un . a la fin manquant la ligne "+numLigne);
        }


        int indexDeb = ligne.indexOf("(");
        int indexFin = ligne.indexOf(")");

        if (indexDeb == -1 || indexFin != ligne.length() - 2) { // exception s'il n'y a pas de '(' ou si ')' n'est pas l'avant dernier caractère 'personne(..).'
            throw new GroupeVoyageParserException("Erreur ligne " + numLigne + " : parenthèses manquantes ou mal placées.");
        }

        String[] arguments = ligne.substring(indexDeb+1, indexFin).split(",");  // on garde seulement ce qui est dans la parenthèse de la ligne du fichier , et on crée un tableau contenant chaque arguments
        return arguments;
    }

    /**
     * permet d'ajouter une personne au groupe de voyage
     * @param ligne la ligne du fichier d'entrée
     * @param numLigne numéro de la ligne ( permet de facilité l'utilisateur en cas d'exception relevée )
     * @throws GroupeVoyageParserException
     * @throws GroupeVoyageException 
     */
    public void ajoutPersonne(String ligne, int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        String[] arguments = getArguments(ligne, numLigne);
        if ( arguments.length != 1){
            throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, nombre arguments attendus : 1 , reçus : " + arguments.length);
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
            throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, nombre arguments attendus : 1 , reçus : " + arguments.length);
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
            throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, nombre arguments attendus : 2 , reçus : " + arguments.length);
        }
        try{
            Personne p1 = gp.getUnePersonne(arguments[0]);
            Personne p2 = gp.getUnePersonne(arguments[1]);
            gp.ajouterRelation(p1, p2);
        }catch(GroupeVoyageException gve){
            System.out.println("'" + ligne +  "'\n" +"erreur ligne " + numLigne + gve.getMessage());
        }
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
            throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, nombre arguments attendus : " + gp.getTailleGroupePersonnes() + 1 + " , reçus : " + arguments.length);
        }
        String[] prefs = new String[arguments.length-1];
        for ( int i = 1; i < arguments.length; i++){
            if ( !gp.getChambres().contains(arguments[i])){
                throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, chambre " + arguments[i] + " inexistante");
            }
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
            boolean estvide=true;
            int numLigne = 0;
            int etape = 0;
            int nbPersonne = 0;
            int nbChambre = 0;
            int nbPreferencesManquantes = 0;
            while ((ligne = bReader.readLine()) != null){
                numLigne++;
                if ( ligne.startsWith("personne(")){
                    if ( etape != 0){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    nbPersonne++;
                    ajoutPersonne(ligne, numLigne);
                    estvide=false;
                }
                else if ( ligne.startsWith("chambre(")){
                    if ( etape == 0)
                        etape = 1;
                    if ( etape != 1){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    nbChambre++;
                    ajoutChambre(ligne, numLigne);
                    estvide=false;
                }
                else if ( ligne.startsWith("deteste(")){
                    if ( nbChambre != nbPersonne){
                        throw new GroupeVoyageException("Erreur, nombre de chambre differente du nombre de personnes initialisées");
                    }
                    if ( etape == 1)
                        etape = 2;
                    if ( etape != 2){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    estvide=false;
                    ajoutDeteste(ligne, numLigne);
                }
                else if ( ligne.startsWith("preferences(")){
                    if ( nbChambre != nbPersonne){
                        throw new GroupeVoyageException("Erreur, nombre de chambre differente du nombre de personnes initialisées");
                    }
                    if ( etape == 1 || etape == 2)     
                        etape = 3;
                    if ( etape != 3){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    estvide=false;
                    ajoutPreferences(ligne, numLigne);
                }
                else {
                    throw new GroupeVoyageParserException("Format de fichier incorrect à la ligne "+ numLigne +"\n'" + ligne+ "'");
                }
            }
            if(estvide){
                throw new GroupeVoyageParserException("Erreur, fichier vide");
            }
            if(getGroupeVoyage().getTailleGroupePersonnes() == 0){
                throw new GroupeVoyageException("Erreur, aucune personne initialisée");
            }

            for ( Personne p : gp.getGroupePersonnes()){
                if ( p.getPreferences() == null){
                    nbPreferencesManquantes++;
                }
            }

            if(nbPreferencesManquantes == nbPersonne){
                throw new GroupeVoyageException("Erreur, aucune préférence initialisée");
            }
            else if(nbPreferencesManquantes < nbPersonne){
                throw new GroupeVoyageException("Erreur, " + nbPreferencesManquantes + (nbPreferencesManquantes>1 ? " personnes n'ont" : " personne n'a") + " pas de préférences initialisées");
            }
        }
        return gp;
    }

    /**
     * Permet de sauvegarder les informations sous forme d'un fichier texte
     * dans le même dossier que le fichier d'entrée
     * @param output le nom du fichier de sortie 
     * @throws IOException
     * @throws AffectationException 
     */
    public void sauvegarderSolution(String output, Affectation aff) throws IOException, AffectationException{
        if ( ("tests/"+output).equals(chemin)){
            throw new IOException("erreur, nom de fichier de sortie égal au nom du fichier d'entrée");
        }
        
        try(BufferedWriter bWriter = new BufferedWriter(new FileWriter("tests/"+output))){
            
            //copie du fichier d'entrée vers le fichier de sortie
            BufferedReader bReader = new BufferedReader(new FileReader(chemin));
            String str = null;
            while ( (str = bReader.readLine()) != null){
                bWriter.write(str);
                bWriter.write("\n");
                bWriter.flush();
            }
            bReader.close();
            
            //écriture de l'affectations
            for ( Personne p : gp.getGroupePersonnes()){
                bWriter.write("affectation("+p.getNom()+":"+aff.getChambre(p)+").\n");
            }
        }
    }
}
