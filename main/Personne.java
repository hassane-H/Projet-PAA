package main;
import java.util.ArrayList;
import java.util.List;

public class Personne {
    
    private String nom;               // nom de la personne
    private String[] preferences;        // liste de préférences de chambres dans l'ordre [1,2,3] <=> 1 > 2 > 3
    private List<Personne> aimePas;    // liste des personnes qui sont jalousés
    private String chambre;              // numéro de la chambre qui lui est attribué

    /**
     * Crée une personne avec le nom indiqué.
     * @param nom nom de la personne
     */
    public Personne(String nom){
        this.nom = nom;
        this.preferences = null;
        this.aimePas = new ArrayList<Personne>();
        this.chambre = null;
    }

    /**
     * getteur du nom
     * @return le nom de la personne
     */
    public String getNom(){
        return nom;
    }

    /**
     * getteur des préférences de chambres
     * @return le tableau de préférences de chambres (null si aucune préférence)
     */
    public String[] getPreferences(){
        if ( preferences == null){
            return null;
        }
        String[] prefs = new String[preferences.length];
        for (int i = 0 ; i < preferences.length; i++){
            prefs[i] = preferences[i];
        }
        return prefs;
    }

    /**
     * getteur de la chambre
     * @return le numéro de la chambre attribuée (null si aucune chambre attribuée)
     */
    public String getChambre(){
        return chambre;
    }

    /**
     * getteur de la liste des personnes qu'elle n'aime pas
     * @return la liste des personnes qu'elle n'aime pas
    */
    public List<Personne> getAimePas(){
        ArrayList<Personne> ap = new ArrayList<>();
        for ( Personne p : aimePas){
            ap.add(p);
        }
        return ap;
    }

    /**
     * ajout d'une personne pas aimé
     * @param p personne que cette personne n'apprécie pas
     */
    public void ajoutAimePas(Personne p){
        this.aimePas.add(p);
    }

    /**
     * ajout des préférences
     * @param prefs chambres classées de la plus à la moins préférée
     */
    public void setPreferences(String[] prefs){
        this.preferences = prefs.clone();
    }

    /**
     * permet d'attribuer une chambre
     * @param chambre la chambre qu'on lui attribut
     */
    public void ajoutChambre(String chambre){
        this.chambre = chambre;
    }
    

    /**    (non-Javadoc)
     * 
     * @param o objet à comparer à cette personne
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object o){
        if ( (o == null) || !(o instanceof Personne) ){
            return false;
        }
        if ( o == this ){
            return true;
        }
        Personne p = (Personne) o;
        return p.getNom().equals(this.getNom());
    }


    /**    (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override 
    public String toString() {
    
    StringBuilder sb = new StringBuilder();
    sb.append(nom);
    if ( chambre == null){
        sb.append(" n'a pas de chambre");
    }
    else{
        sb.append(" à la chambre " + chambre);
    }
    sb.append("\npreferences : ");
    if ( preferences != null ){
        sb.append(String.join(" > " , preferences));
    }
    if ( aimePas.size() == 0){
        sb.append("\n est indifférent");
    }
    else{
        sb.append("\n n'aime pas ");
        for (Personne p : aimePas){
            sb.append(" " + p.getNom());
        }
    }
    return new String(sb);
    
    }
} 
