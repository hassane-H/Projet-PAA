package main;

public class GroupeVoyageParser {
    // lire le fichier .txt et en sortir les infos
    private GroupeVoyage gp;
    private String chemin;

    public GroupeVoyageParser(String chemin){
        this.chemin = chemin;
        this.gp = new GroupeVoyage();
    }

    /**
     * ajout d'une Personne dans le groupe
     * @param p la personne qui est ajoutée
     */
    private void ajoutPersonne(Personne p){
        gp.ajoutPersonne(p);;
    }


    /**
     * Crée et ajoute une personne dans le gp selon une ligne du fichier
     * @param ligne correspond a une ligne du fichier 
     * @param numLigne correspond au numero de la ligne du fichier 
     * @throws GroupeVoyageParserException
     */
    public void ajoutPersonne(String ligne, int numLigne) throws GroupeVoyageParserException{
        if ( !ligne.endsWith(".")){
            throw new GroupeVoyageParserException(("erreur la ligne "+numLigne+" ne finit pas par un point"));
        }
        
        int indexDeb = ligne.indexOf("(");
        int indexFin = ligne.indexOf(")");
        Personne p = new Personne(ligne.substring(indexDeb+1, indexFin-1));
        ajoutPersonne(p);
    }


    /**
     * Ajoute une relation deteste entre 2 personnes 
     * @param ligne
     * @param numLigne
     * @throws GroupeVoyageParserException
     */
    public void ajoutDeteste(String ligne, int numLigne) throws GroupeVoyageParserException{
        if ( !ligne.endsWith(".")){
            throw new GroupeVoyageParserException(("erreur la ligne "+numLigne+" ne finit pas par un point"));
        }
        int indexDeb = ligne.indexOf("(");
        int indexFin = ligne.indexOf(")");
        String[] arguments = ligne.substring(indexDeb+1, indexFin).split(",");  // ["nom_personne_1", "nom_persone_2"]
        if ( arguments.length != 2){
            System.out.println("erreur sur le nombre d'arguments à la ligne "+numLigne+" du fichier ");
        }
        try{
            gp.getUnePersonne( arguments[0] ).ajoutAimePas(gp.getUnePersonne(arguments[1]));
        }catch(GroupeVoyageException gve){
            System.out.println("erreur personne inexistante :" + gve.getMessage());
        }
    }

    public void ajoutPreferences(String ligne , int numLigne) throws GroupeVoyageParserException, GroupeVoyageException{
        if ( !ligne.endsWith(".")){
            throw new GroupeVoyageParserException(("erreur la ligne "+numLigne+" ne finit pas par un point"));
        }
        int indexDeb = ligne.indexOf("(");
        int indexFin = ligne.indexOf(")");
        String[] arguments = ligne.substring(indexDeb+1, indexFin).split(",");
        if ( arguments.length != gp.getGroupePersonnes().size() - 1){
            throw new GroupeVoyageParserException("Erreur sur le nombres d'arguments à la ligne "+numLigne+" du fichier");
        }
        String[] prefs = new String[arguments.length-1];
        gp.getUnePersonne(arguments[0]).setPreferences(prefs);
    }
}
