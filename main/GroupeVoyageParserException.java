package main;
public class GroupeVoyageParserException extends Exception {

    /**
     * Crée une exception décrivant une erreur de format du fichier.
     * @param s description de l'erreur
     */
    public GroupeVoyageParserException(String s){
        super(s);
    }
}
