package main;
import java.util.ArrayList;
import java.util.HashSet;




public class GroupeVoyage {

    private ArrayList<Personne> groupePersonnes;    // [A, B, C, D]
    private ArrayList<String> chambres;
    
    public GroupeVoyage(){
        this.groupePersonnes = new ArrayList<>();
        this.chambres = new ArrayList<>();
    }

    public void init(int n){
        if (n < 1 || n > 26) {
            throw new IllegalArgumentException("Le nombre de personnes doit être compris entre 1 et 26.");
        }
        for (int i = 0; i < n; i++) {
            groupePersonnes.add(new Personne(String.valueOf((char) ('A' + i))));
            chambres.add(String.valueOf(i+1));
        }
    }

    public void ajoutPersonne(Personne p){
        groupePersonnes.add(p);
    }

    public void ajoutChambre(String nom) throws GroupeVoyageException{
        if (chambres.contains(nom) ){
            throw new GroupeVoyageException("Ce nom de chambre est déjà utilisé");
        }
        chambres.add(nom);
    }
 
    public boolean chambreExiste(String nom){
        return chambres.contains(nom);
    }

    public int nombreChambres(){
        return chambres.size();
    }

    public ArrayList<String> getChambres(){
        return chambres;
    }
    /**
     * Permet de vérifier que chaque personne a des préférences 
     * @throws GroupeVoyageException
     * @return true si toutes les personnes ont des préférences initialisées , false sinon
     */
    public boolean verifierInitialisation() throws GroupeVoyageException{
        boolean initialise = true;
        ArrayList<Personne> listePasInitialisees = new ArrayList<Personne>();
        for ( Personne p : groupePersonnes){
            if ( p.getPreferences() == null){
                listePasInitialisees.add(p);
                initialise = false;
            }
        }
        if ( !initialise ){ 
            StringBuilder sb = new StringBuilder();
            for ( Personne p : listePasInitialisees){
                sb.append(" " + p.getNom());
            }
            throw new GroupeVoyageException("Les préférences des personnes " + sb + " n'ont pas été initialisées");
        }
        return initialise;
    }


    /**
     * Permet d'ajouter une relation "aime pas" entre 2 personnes 
     * @param p1 la 1ere personne qui n'aime pas la 2ème
     * @param p2 la personne qui n'est pas aimé , et donc qui n'aime donc pas la 1ère personne
     */
    public void ajouterRelation(Personne p1 , Personne p2) throws GroupeVoyageException{
        if ( p1.equals(p2)){
            throw new GroupeVoyageException("Les 2 personnes sont les memes");
        }
        else if ( p1.getAimePas().contains(p2) || p2.getAimePas().contains(p1)){
            throw new GroupeVoyageException( p1.getNom() + " n'aime déjà pas " + p2.getNom() );
        }
        p1.ajoutAimePas(p2);
        p2.ajoutAimePas(p1);
    }




    /**
     * Permet d'initialiser les préférences d'une personne
     * @param p1 la personne dont on veux donner les préférences
     * @param preferences la liste d'entiers correspondant aux préférences de la personne dans l'ordre
     * @throws GroupeVoyageException
     */
    public void ajouterPreferences(Personne p1, String[] preferences) throws GroupeVoyageException{
        int nbChambres = groupePersonnes.size();
        HashSet<String> ensPreferences = new HashSet<String>();

        if ( preferences.length != groupePersonnes.size() ){
            throw new GroupeVoyageException("la taille de la liste de préférences est inexacte");
        }

        for ( String numChambre : preferences){
            ensPreferences.add(numChambre);
        }
        if ( ensPreferences.size() != nbChambres) {
            throw new GroupeVoyageException("Il faut entrer " + nbChambres + " chambres ,nb de chambre recu : " + ensPreferences.size());
        }
        
        p1.setPreferences(preferences);
    }



    /**
    *Permet de récuperer la Personne en fonction de son nom
    *@param nom le nom de la personne
    *@return la Personne en fonction de son nom
    */
    public Personne getUnePersonne(String nom) throws GroupeVoyageException{
        for ( Personne p : groupePersonnes){
            if ( p.getNom().equals(nom)){
                return p;
            }
        }
        throw new GroupeVoyageException("la personne " + nom + " n'a pas été trouvée");
    }
    

    /**
     * 
     * @return le nom de chaque personnes du groupe sur forme de chaine de caractères
     */
    public String nomsString(){
        StringBuilder sb = new StringBuilder();
        for ( Personne p : groupePersonnes){
            sb.append(" " + p.getNom());
        }
        return new String(sb);
    }


    /**
     * 
     * @param chambre est la chambre dont on veux vérifié si elle est déjà attribuée
     * @return true si une chambre a déjà été attribuée, false sinon
     */
    public boolean chambreAttribuee(String chambre){
        for ( Personne p : groupePersonnes){
            if ( p.getChambre() != null){
                if (p.getChambre().equals(chambre) ){
                    return true;
                }
            }
        }
        return false;
    }



    /**
     * permet de calculer une solution naïve en attribuant a chacun sa chambre préférée disponible
     */
    public void calculSolutionNaive(){
        for ( Personne p : groupePersonnes){
            for (int rangPref = 0; rangPref < groupePersonnes.size(); rangPref++){
                if ( !(chambreAttribuee( p.getPreferences()[rangPref]) )){  // si la i-ème chambre n'a pas encore été attrbuée
                    p.ajoutChambre(p.getPreferences()[rangPref]);
                    break;
                }
            }
        }
    }


    /**
     * 
     * @return la chambre de chaque personne 
    */
    public String getSolutionNaive(){
        StringBuilder sb = new StringBuilder();

        for ( Personne p : groupePersonnes){
            sb.append( p.getNom() + ":" + p.getChambre() + "\n");
        }

        return new String(sb);
    }

    /**
     * 
     * @param p la personne dont on veux vérifier si elle est jalouse
     * @return true si la personne p est jalouse
     */
    public boolean personneJalouse(Personne p){
        boolean jalouse = false;
        for (String chambreAssignee : p.getPreferences()){
            if ( chambreAssignee.equals( p.getChambre() ) ){
                break;
            }
            
            for (Personne jaloux : p.getAimePas()){
                if ( chambreAssignee.equals( jaloux.getChambre() ) ){
                    return true;
                }
            }
        }
    return jalouse;
    }

    

    /** 
     * 
     * @return le score de jalousie du groupe de personnes
    */
    public int scoreJalousie(){
        int scoreJalousie = 0;
        for (Personne p : groupePersonnes) {
            if ( personneJalouse(p)){
                scoreJalousie++;
            }
        }
        return scoreJalousie;
    }

    /**
     * Permet d'échanger les chambres de 2 personnes
     * @param A la 1ère personne dont on veux échanger la chambre avec la 2ème
     * @param B la 2ème personne dont on veux échanger la chambre avec la 1ère
     * @throws GroupeVoyageException
     */
    public void echangerChambres(Personne A, Personne B) throws GroupeVoyageException {
        if (A == null || B == null || !groupePersonnes.contains(A) || !groupePersonnes.contains(B)) {
            throw new GroupeVoyageException("erreur, l'une des personnes n'existe pas ");
        }
        if (A.equals(B)) {
            throw new GroupeVoyageException("erreur, une personne ne peut pas échanger sa chambre avec elle-même");
        }

        String chambreA = A.getChambre();
        String chambreB = B.getChambre();
        A.ajoutChambre(chambreB);
        B.ajoutChambre(chambreA);
    }

    /**    (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override 
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for ( Personne p : groupePersonnes){
            sb.append("---------------------------\n");
            sb.append(p.toString()+"\n");
        }
        return new String(sb);
    }

    /**    
     * 
     * @return le groupe de personnes
     */
    public int  getTailleGroupePersonnes() {
        return groupePersonnes.size();
    }

    public ArrayList<Personne> getGroupePersonnes() {
        return groupePersonnes;
    }


    public String SolutionAuto(int k){
        int i=0;
        calculSolutionNaive();
        String S = getSolutionNaive();
        int scoreS = scoreJalousie(); 
        int tailleGroupe = getTailleGroupePersonnes();
        if (tailleGroupe < 2) {
            return S;
        }

        while(i<k){
            int indexP = (int) (Math.random() * tailleGroupe);
            int indexQ = (int) (Math.random() * (tailleGroupe - 1));
            if (indexQ >= indexP) {
                indexQ++;
            }
            Personne p = groupePersonnes.get(indexP);
            Personne q = groupePersonnes.get(indexQ);
            try{
                echangerChambres(p,q);
            }catch(GroupeVoyageException e){
                System.out.println("erreur groupe voyage : " + e.getMessage());
            }catch (Exception e) {
                System.out.println("erreur inconnue : " + e.getMessage());
            } 
            calculSolutionNaive();
            String T = getSolutionNaive();
            int scoreT = scoreJalousie();
            if(scoreS > scoreT){
                S = T;
                scoreS = scoreT;
            }
            i++;
        }
        return S;
    }

}
