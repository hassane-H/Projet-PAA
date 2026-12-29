package main;

public class AffectationException extends Exception {
    
    /**
     * Crée une exception décrivant une erreur d'affectation.
     * @param message description de l'erreur
     */
    public AffectationException(String message){
        super(message);
    }
}
