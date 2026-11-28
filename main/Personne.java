package main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Personne {
    
    private String nom;               // nom de la personne
    private int[] preferences;        // liste de préférences de chambres dans l'ordre [1,2,3] <=> 1 > 2 > 3
    private List<Personne> aimePas;    // liste des personnes qui sont jalousés
    private int chambre;              // numéro de la chambre qui lui est attribué

    public Personne(String nom){
        this.nom = nom;
        this.preferences = null;
        this.aimePas = new ArrayList<Personne>();
        this.chambre = 0;
    }

    public String getNom(){
        return nom;
    }

    public int[] getPreferences(){
        if ( preferences == null){
            return null;
        }
        int[] prefs = new int[preferences.length];
        for (int i = 0 ; i < preferences.length; i++){
            prefs[i] = preferences[i];
        }
        return prefs;
    }

    public int getChambre(){
        return chambre;
    }

    public List<Personne> getAimePas(){
        return aimePas;
    }

    public void ajoutAimePas(Personne p){
        this.aimePas.add(p);
    }

    public void setPreferences(int[] prefs){
        this.preferences = prefs.clone();
    }

    /**
     * permet d'attribuer une chambre
     * @param chambre la chambre qu'on lui attribut
     */
    public void ajoutChambre(int chambre){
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
        if ( o == this){
            return true;
        }
        Personne p = (Personne) o;
        return (this.nom.equals(p.nom))
        && ( Arrays.equals(this.preferences, p.preferences)
        && ( this.aimePas.equals(p.aimePas)) );
    }


    /**    (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override 
    public String toString() {
    
    StringBuilder sb = new StringBuilder();
    sb.append(nom);
    if ( chambre == 0){
        sb.append(" n'a pas de chambre");
    }
    else{
        sb.append(" à la chambre " + chambre);
    }
    sb.append("\npreferences : ");
    if ( preferences != null ){
        for ( int pref : preferences){
            sb.append(" " + pref);
        }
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
