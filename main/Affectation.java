package main;

import java.util.HashSet;
import java.util.LinkedHashMap;

import java.util.Set;

public class Affectation {
    private LinkedHashMap<Personne, String> affectations;

    public Affectation(){
        this.affectations = new LinkedHashMap<>();
    }

    /**
     * Copie une affectation existante.
     * @param affectation affectation à copier
     */
    public Affectation(Affectation affectation) {
        this.affectations = new LinkedHashMap<>(affectation.getAffectations());
    }

    /**
     * permet d'affecter une chambre a une personne p
     * @param p personne à laquelle attribuer la chambre
     * @param chambre chambre à attribuer
     * @throws AffectationException
    */
    public void attribuer(Personne p, String chambre) throws AffectationException{
        if ( p == null || chambre == null){
            throw new AffectationException("chambre ou personne null");
        }
        this.affectations.put(p, chambre);
    }

    /**
     * getteur des affectations
     * @return le dictionnaire des affectations
     */
    public LinkedHashMap<Personne,String> getAffectations(){
        
        return new LinkedHashMap<>(affectations);
    }
    /**
     * boolean pour savoir si une chambre est occupée
     * @param chambre chambre à vérifier
     * @return true si la chambre est occupée
     */
    public boolean estOccupee(String chambre){
        return this.affectations.containsValue(chambre);
    }

    /**
     * getteur de la chambre de la personne p
     * @param p personne dont on recherche la chambre
     * @return la chambre de la personne p
     * @throws AffectationException
     */
    public String getChambre(Personne p) throws AffectationException{
        if ( this.affectations.get(p) == null){
            throw new AffectationException("aucune chambre attribuée");
        }
        return this.affectations.get(p);
    }

    /**
     * permet d'echanger les chambres de 2 personnes
     * @param p1 première personne concernée par l'échange
     * @param p2 seconde personne concernée par l'échange
     * @throws AffectationException
     */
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

    /**
     * 
     * @return la taille de l'affectation 
     */
    public int tailleAffectation(){
        return this.affectations.size();
    }

    /**
     * getteur de l'ensemble des personnes du groupe
     * @return l'ensemble des personnes du groupe
     */
    public Set<Personne> getPersonnes(){
        Set<Personne> sp = new HashSet<>() {
            
        };
        for ( Personne p : this.affectations.keySet()){
            sp.add(p);
        }
        return sp;
    }

    /**    (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (  Personne p : this.affectations.keySet()){
            sb.append(p.getNom()+":"+this.affectations.get(p)+"\n");
        }
        return sb.toString();
    }

}
