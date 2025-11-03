package cal.info;

public class Tache {
    private String titre;
    private String description;
    private int priorite; // 1-5 (1 étant la plus haute)
    private String categorie;

    /**
     * Constructeur de la classe Tache
     *
     * @param titre Le titre de la tâche
     * @param description La description détaillée de la tâche
     * @param priorite La priorité de la tâche (1-5, 1 étant la plus haute)
     * @param categorie La catégorie de la tâche
     */
    public Tache(String titre, String description, int priorite, String categorie) {
        this.titre = titre;
        this.description = description;
        setPriorite(priorite); // Utilisation de la méthode setPriorite pour la validation
        this.categorie = categorie;
    }

    // Getters
    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }

    public int getPriorite() {
        return priorite;
    }

    public String getCategorie() {
        return categorie;
    }

    // Setters avec validation
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriorite(int priorite) {
        // Validation de la priorité (entre 1 et 5)
        if (priorite < 1 || priorite > 5) {
            throw new IllegalArgumentException("La priorité doit être comprise entre 1 et 5");
        }
        this.priorite = priorite;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return String.format("[P%d] %s - %s (%s)",
                priorite, titre, description, categorie);
    }
}
