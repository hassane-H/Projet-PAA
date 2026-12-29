package main;
import java.util.ArrayList;
import java.util.List;

public class Personne {
    
    private String nom;               // nom de la personne
    private String[] preferences;        // liste de préférences de chambres dans l'ordre [1,2,3] <=> 1 > 2 > 3
    private List<Personne> aimePas;    // liste des personnes qui sont jalousés
    private String chambre;              // numéro de la chambre qui lui est attribué

    public Personne(String nom){
        this.nom = nom;
        this.preferences = null;
        this.aimePas = new ArrayList<Personne>();
        this.chambre = null;
    }

    public String getNom(){
        return nom;
    }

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
     * @return
     */
    public String getChambre(){
        return chambre;
    }

    /**
     * getteur de la liste des personnes qu'elle n'aime pas
     * @return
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
     * @param p
     */
    public void ajoutAimePas(Personne p){
        this.aimePas.add(p);
    }

    /**
     * ajout des préférences
     * @param prefs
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
