package main;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;




public class GroupeVoyage {

    private ArrayList<Personne> groupePersonnes;    // [A, B, C, D]
    private ArrayList<String> chambres;
    
    public GroupeVoyage(){
        this.groupePersonnes = new ArrayList<>();
        this.chambres = new ArrayList<>();
    }
    /**
     * instancie les personnes et les chambres
     * @param n
     */
    public void init(int n){
        if (n < 1 || n > 26) {
            throw new IllegalArgumentException("Le nombre de personnes doit être compris entre 1 et 26.");
        }
        for (int i = 0; i < n; i++) {
            groupePersonnes.add(new Personne(String.valueOf((char) ('A' + i))));
            chambres.add(String.valueOf(i+1));
        }
    }
    
    /**
     * Permet d'ajouter une personne au groupe
     * @param p
     * @throws GroupeVoyageException
     */
    public void ajoutPersonne(Personne p) throws GroupeVoyageException{
        if ( this.groupePersonnes.contains(p)){
            throw new GroupeVoyageException("erreur personne déjà présente dans le groupe ");
        }
        groupePersonnes.add(p);
    }

    /**
     * permet d'ajouter une chambre
     * @param nom
     * @throws GroupeVoyageException
     */
    public void ajoutChambre(String nom) throws GroupeVoyageException{
        if (chambres.contains(nom) ){
            throw new GroupeVoyageException("Ce nom de chambre est déjà utilisé");
        }
        chambres.add(nom);
    }

    /**
     * permet de vérifier qu'une chambre existe bien
     * @param nom
     * @return vrai si la chambre existe , false sinon 
     */
    public boolean chambreExiste(String nom){
        return chambres.contains(nom);
    }
    /**
     * 
     * @return le nombre de chambres
     */
    public int nombreChambres(){
        return chambres.size();
    }

    /**
     * getteur de l'ensemble des chambres du groupe
     * @return
     */
    public ArrayList<String> getChambres(){
        return new ArrayList<>(chambres);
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
            if ( !chambreExiste(numChambre)){
                throw new GroupeVoyageException("chambre " + numChambre +" inexistante");
            }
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

    /***
     * Algorithme de solution naïve , affecte la chambre préférée a la personne i si elle n'est pas déjà prise
     * @return
     * @throws AffectationException
     */
    public Affectation solutionNaive() throws AffectationException{
        Affectation aff = new Affectation();
        for ( Personne p : groupePersonnes){
            for (int rangPref = 0; rangPref < groupePersonnes.size(); rangPref++){
                String prefRangi = p.getPreferences()[rangPref];
                if ( !(aff.estOccupee( prefRangi) )){  // si la i-ème chambre n'a pas encore été attrbuée
                    aff.attribuer(p, prefRangi);
                    break;
                }
            }
        }
        return aff;
    }
    

    /**
     * 
     * @return l'affectation proposée par l'algorithme naïf sous forme de String
     * @throws AffectationException 
    */
    public String getSolutionNaive() throws AffectationException{
        return solutionNaive().toString();
    }

    /**
     * permet de savoir si une personne p est jalouse 
     * @param p la personne
     * @param aff l'affectation proposée
     * @return true si p est jaloux , false sinon
     * @throws AffectationException
     */
    public boolean estJalouse(Personne p, Affectation aff) throws AffectationException{
        for ( String chambrePreferee : p.getPreferences()){
            if ( chambrePreferee.equals( aff.getChambre(p))){
                break;
            }

            for ( Personne jaloux : p.getAimePas()){
                if ( chambrePreferee.equals ( aff.getChambre(jaloux))){
                    return true;
                }
            }
        }
        return false;
    }


    /**
     * 
     * @param aff
     * @return le nombre de personnes jalouse au moins 1 fois
     * @throws AffectationException
     */
    public int scoreJalousie(Affectation aff) throws AffectationException{
        int scoreJalousie = 0;
        for ( Personne p : groupePersonnes){
            if ( estJalouse(p, aff)){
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

    /**
     * getteur de la liste des personnes du groupe
     * @return
     */
    public ArrayList<Personne> getGroupePersonnes() {
        ArrayList<Personne> al = new ArrayList<>(groupePersonnes);
        return al;
    }

    /**
     * algorithme d'affectation des chambres basé sur le cours 
     * Modifications : 
     * Boucle kReel qui depend de k et de la taille du groupe au carré ( Kreel = k*tailleGroupe² )
     * @param k nombre arbitraire ( choix de 50 dans notre Main )
     * @return une affectation si elle est meilleure que celle déjà retenue ( si son coût est strictement inferieure )
     * @throws AffectationException
     */
    public Affectation solutionAuto(int k) throws AffectationException {
        Affectation meilleureAff = solutionNaive();
        int meilleurScore = scoreJalousie(meilleureAff);
        int tailleGroupe = getTailleGroupePersonnes();
        if (tailleGroupe < 2 || meilleurScore == 0) {
            return meilleureAff;
        }

        List<Personne> candidats = new ArrayList<>();
        for (Personne pers : groupePersonnes) {
            if (!pers.getAimePas().isEmpty()) {
                candidats.add(pers);
            }
        }

        int etapesParEssai = tailleGroupe * tailleGroupe;

        for (int essai = 0; essai < k && meilleurScore > 0; essai++) {
            Affectation aff = new Affectation(meilleureAff);

            // Dès le 2e essai, on applique 2 à 4 échanges aléatoires pour sortir du minimum local
            if (essai > 0) {
                int nbPerturbations = 2 + (essai % 3);
                for (int m = 0; m < nbPerturbations; m++) {
                    int a = (int) (Math.random() * tailleGroupe);
                    int b = (int) (Math.random() * (tailleGroupe - 1));
                    if (b >= a) {
                        b++;
                    }
                    aff.echanger(groupePersonnes.get(a), groupePersonnes.get(b));
                }
            }

            int scoreAff = scoreJalousie(aff);
            int stagnation = 0;

            for (int i = 0; i < etapesParEssai && meilleurScore > 0; i++) {
                Affectation affTmp = new Affectation(aff);
                Personne p;
                Personne q;

                if (!candidats.isEmpty() && stagnation < tailleGroupe) {
                    p = candidats.get((int) (Math.random() * candidats.size()));
                    List<Personne> ennemis = new ArrayList<>(p.getAimePas());
                    q = ennemis.get((int) (Math.random() * ennemis.size()));
                } else {
                    int indexP = (int) (Math.random() * tailleGroupe);
                    int indexQ = (int) (Math.random() * (tailleGroupe - 1));
                    if (indexQ >= indexP) {
                        indexQ++;
                    }
                    p = groupePersonnes.get(indexP);
                    q = groupePersonnes.get(indexQ);
                }

                affTmp.echanger(p, q);
                int scoreAffTmp = scoreJalousie(affTmp);

                // <= permet de traverser les plateaux (2 échanges successifs nécessaires)
                if (scoreAffTmp <= scoreAff) {
                    if (scoreAffTmp < scoreAff) {
                        stagnation = 0;
                    } else {
                        stagnation++;
                    }
                    aff = affTmp;
                    scoreAff = scoreAffTmp;

                    if (scoreAff < meilleurScore) {
                        meilleureAff = new Affectation(aff);
                        meilleurScore = scoreAff;
                    }
                } else {
                    stagnation++;
                }
            }
        }
        return meilleureAff;
    }

}
