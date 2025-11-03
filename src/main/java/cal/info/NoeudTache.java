package cal.info;

public class NoeudTache {
    private Tache tache;
    private NoeudTache suivant;

    public NoeudTache(Tache tache) {
        this.tache = tache;
    }

    public Tache getTache() {
        return tache;
    }

    public void setTache(Tache tache) {
        this.tache = tache;
    }

    public NoeudTache getSuivant() {
        return suivant;
    }

    public void setSuivant(NoeudTache suivant) {
        this.suivant = suivant;
    }
}
