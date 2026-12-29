package main;

public class GroupeVoyageException extends Exception {
    
    /**
     * Crée une exception décrivant une erreur liée au groupe de voyage.
     * @param s description de l'erreur
     */
    public GroupeVoyageException(String s){
        super(s);
    }
}
