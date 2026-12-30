package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
public class GroupeVoyageParser {
    
    private GroupeVoyage gp;
    private String chemin;

    /**
     * Crée un parseur pour le fichier indiqué.
     * @param chemin chemin du fichier à lire
     */
    public GroupeVoyageParser(String chemin){
        this.chemin = chemin;
        this.gp = new GroupeVoyage();
    }

    /**
     * getteur du groupe de voyage
     * @return le groupe de voyage gp
     */
    public GroupeVoyage getGroupeVoyage(){
        return gp;
    }

    /**
     * getteur du chemin du fichier d'entrée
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
        for (int i = 0; i < arguments.length; i++){
            arguments[i] = arguments[i].trim();
        }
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
        try {
        gp.ajoutPersonne(new Personne(arguments[0]));
        } catch (GroupeVoyageException gve) {
            throw new GroupeVoyageParserException("(ligne " + numLigne + ") " + gve.getMessage());
        }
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
        try {
            gp.ajoutChambre(arguments[0]);
        } catch (GroupeVoyageException gve) {
            throw new GroupeVoyageParserException("(ligne " + numLigne + ") " + gve.getMessage());
        }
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
            throw new GroupeVoyageParserException("'" + ligne +  "'\nerreur ligne " + numLigne + " : " + gve.getMessage());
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
        Set<String> dejaVues = new HashSet<>();
        if ( arguments.length != gp.getTailleGroupePersonnes() + 1){
            throw new GroupeVoyageParserException("(ligne " + numLigne + ") Erreur, nombre arguments attendus : " + (gp.getTailleGroupePersonnes() + 1) + ", reçus : " + arguments.length);
        }
        String[] prefs = new String[arguments.length-1];
        for ( int i = 1; i < arguments.length; i++){
            if ( !gp.getChambres().contains(arguments[i])){
                throw new GroupeVoyageParserException("(ligne "+numLigne+") " + "Erreur, chambre " + arguments[i] + " inexistante");
            }
            if (!dejaVues.add(arguments[i])) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") La chambre '" + arguments[i]
                + "' est répétée dans les préférences de '" + arguments[0] + "'.");
            }
            prefs[i-1] = arguments[i];
            
        }

        try {
        Personne p = gp.getUnePersonne(arguments[0]);
        if (p.getPreferences() != null) {
            throw new GroupeVoyageParserException("(ligne " + numLigne + ") Les préférences de '" + arguments[0] + "' sont déjà définies.");
        }
        gp.ajouterPreferences(p, prefs);
        } catch (GroupeVoyageException gve) {
            throw new GroupeVoyageParserException("(ligne " + numLigne + ") " + gve.getMessage());
        }
    }


     
    /**
     * Permet de lire le fichier en entrée et de créer le groupe de voyage selon son contenu 
     * @return le groupe de voyage 
     * @throws IOException
     * @throws GroupeVoyageException
     * @throws GroupeVoyageParserException
     */
    public GroupeVoyage lectureFichier() throws IOException, GroupeVoyageException, GroupeVoyageParserException{
        verifSyntaxeFichier();
        try ( BufferedReader bReader = new BufferedReader(new FileReader(chemin) ) ){
            String ligne = null;
            boolean estvide=true;
            int numLigne = 0;
            int etape = 0;
            int nbPersonne = 0;
            int nbChambre = 0;
            int nbPreferencesManquantes = 0;
            while ((ligne = bReader.readLine()) != null){
                if (ligne.isBlank()) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Erreur : ligne vide.");
                }
                numLigne++;
                String motCle = ligne.substring(0, ligne.indexOf('(')).trim();
                if ( motCle.equals("personne")){
                    if ( etape != 0){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    nbPersonne++;
                    ajoutPersonne(ligne, numLigne);
                    estvide=false;
                }
                else if ( motCle.equals("chambre")){
                    if ( etape == 0)
                        etape = 1;
                    if ( etape != 1){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    nbChambre++;
                    ajoutChambre(ligne, numLigne);
                    estvide=false;
                }
                else if ( motCle.equals("deteste")){
                    if ( nbChambre != nbPersonne){
                        throw new GroupeVoyageParserException("(ligne " + numLigne + ") Erreur : le nombre de chambres (" + nbChambre + ") est différent du nombre de personnes (" + nbPersonne + ").");
                    }
                    if ( etape == 1)
                        etape = 2;
                    if ( etape != 2){
                        throw new GroupeVoyageParserException("Ordre invalide à la ligne " + numLigne);
                    }
                    estvide=false;
                    ajoutDeteste(ligne, numLigne);
                }
                else if ( motCle.equals("preferences")){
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
                    if (ligne.trim().isEmpty()) {
                        throw new GroupeVoyageParserException("Erreur à la ligne " + numLigne + " : les lignes vides ne sont pas autorisées.");
                    }
                    throw new GroupeVoyageParserException("Format de fichier incorrect à la ligne " + numLigne + ".");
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
            else if (nbPreferencesManquantes > 0) {
                throw new GroupeVoyageException("Erreur, " + nbPreferencesManquantes
                        + (nbPreferencesManquantes > 1 ? " personnes n'ont" : " personne n'a")
                        + " pas de préférences initialisées");
            }
            
        }
        return gp;
    }

    /**
     * permet de verifier la syntaxe du fichier ligne par ligne , une exception est levée si une erreur est trouvée
     * @throws IOException
     * @throws GroupeVoyageParserException
     */
    public void verifSyntaxeFichier() throws IOException, GroupeVoyageParserException{
        try( BufferedReader bReader = new BufferedReader(new FileReader(chemin)) ){
            String ligne;
            int numLigne = 0;

            while (( ligne = bReader.readLine()) != null){
                numLigne++;
                ligne = ligne.trim();
                // On accepte les lignes vides
                if ( ligne.isEmpty()){
                    continue;
                }
                // Verifications du point final 
                if (!ligne.endsWith(".")){
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Point '.' manquant en fin de ligne.");
                }

                // Parenthèses présentes et bien placées juste avant le '.'
                int indexDeb = ligne.indexOf('(');
                int indexFin = ligne.lastIndexOf(')');
                if (indexDeb == -1 || indexFin == -1 || indexDeb > indexFin) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Parenthèse ouvrante ou fermante manquante.");
                }
                if (indexFin != ligne.length() - 2) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Caractères interdits après la parenthèse fermante.");
                }
                //Mot-clé exact avant '('
                String motCle = ligne.substring(0, indexDeb).trim();
                if (!motCle.equals("personne") && !motCle.equals("chambre")
                        && !motCle.equals("deteste") && !motCle.equals("preferences")) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Mot-clé inconnu : '" + motCle + "'.");
                }
                // 4. Contenu des parenthèses non vide (corrige e04) et sans parenthèses imbriquées
            String contenu = ligne.substring(indexDeb + 1, indexFin);
            if (contenu.contains("(") || contenu.contains(")")) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") Parenthèses en trop dans les arguments.");
            }
            if (contenu.trim().isEmpty()) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") Parenthèses vides : au moins un argument est attendu.");
            }

            // Validation de chaque argument : non vide
            String[] arguments = contenu.split(",", -1);
            for (String arg : arguments) {
                String nom = arg.trim();
                if (nom.isEmpty()) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Argument vide (virgule en trop).");
                }
                if (!nom.matches("[a-zA-Z0-9]+")) {
                    throw new GroupeVoyageParserException("(ligne " + numLigne + ") Nom invalide '" + nom
                            + "' : seuls les lettres et les chiffres sont autorisés.");
                }
            }

            // Vérification rapide du nombre d'arguments selon le mot-clé
            if ((motCle.equals("personne") || motCle.equals("chambre")) && arguments.length != 1) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") '" + motCle + "' attend exactement 1 argument.");
            }
            if (motCle.equals("deteste") && arguments.length != 2) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") 'deteste' attend exactement 2 arguments.");
            }
            if (motCle.equals("preferences") && arguments.length < 2) {
                throw new GroupeVoyageParserException("(ligne " + numLigne + ") 'preferences' attend au moins 2 arguments.");
            }

            }
        }
    }
    /**
     * Permet de sauvegarder les informations sous forme d'un fichier texte
     * dans le même dossier que le fichier d'entrée
     * @param output le nom du fichier de sortie 
     * @param aff affectation à ajouter au fichier de sortie
     * @throws IOException
     * @throws AffectationException 
     */
    public void sauvegarderSolution(String output, Affectation aff) throws IOException, AffectationException{
        File fichierEntree = new File(chemin).getCanonicalFile();
        File fichierSortie = new File(output).getCanonicalFile();
        if (fichierEntree.equals(fichierSortie)) {
        throw new IOException("Erreur : le fichier de sortie doit être différent du fichier d'entrée.");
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
                bWriter.write("affectation("+p.getNom()+","+aff.getChambre(p)+").\n");
            }
        }
    }
}
