package main;

import java.util.HashSet;
import java.util.LinkedHashMap;

import java.util.Set;

public class Affectation {
    private LinkedHashMap<Personne, String> affectations;

    public Affectation(){
        this.affectations = new LinkedHashMap<>();
    }

    public Affectation(Affectation affectation) {
        this.affectations = new LinkedHashMap<>(affectation.getAffectations());
    }

    
    public void attribuer(Personne p, String chambre) throws AffectationException{
        if ( p == null || chambre == null){
            throw new AffectationException("chambre ou personne null");
        }
        this.affectations.put(p, chambre);
    }


    public LinkedHashMap<Personne,String> getAffectations(){
        
        return new LinkedHashMap<>(affectations);
    }

    public boolean estOccupee(String chambre){
        return this.affectations.containsValue(chambre);
    }

    public String getChambre(Personne p) throws AffectationException{
        if ( this.affectations.get(p) == null){
            throw new AffectationException("aucune chambre attribuée");
        }
        return this.affectations.get(p);
    }

    public void echanger(Personne p1, Personne p2) throws AffectationException{
        if ( !getPersonnes().contains(p1) || !getPersonnes().contains(p2) ) {
            throw new AffectationException("une des personnes n'est pas dans la liste");
        }
        if ( this.affectations.get(p1) == null || this.affectations.get(p2) == null){
            throw new AffectationException("une des chambres n'a pas été attribuée");
        }
        if ( p1.equals(p2)){
            throw new AffectationException("ces 2 personnes sont les meme , échange impossible");
        }
        String chambre1 = this.affectations.get(p1);
        String chambre2 = this.affectations.get(p2);
        this.affectations.put(p2,chambre1);
        this.affectations.put(p1, chambre2);
    }

    public int tailleAffectation(){
        return this.affectations.size();
    }

    public Set<Personne> getPersonnes(){
        Set<Personne> sp = new HashSet<>() {
            
        };
        for ( Personne p : this.affectations.keySet()){
            sp.add(p);
        }
        return sp;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (  Personne p : this.affectations.keySet()){
            sb.append(p.getNom()+":"+this.affectations.get(p)+"\n");
        }
        return sb.toString();
    }

}
