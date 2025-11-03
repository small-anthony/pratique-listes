package cal.info;

public class GestionnaireTaches {
    private ListeTaches listeTaches;

    // Méthodes pour interagir avec la liste
    // - creerTache(String titre, String description, int priorite, String categorie)
    // - afficherToutesLesTaches()

    /**
     * Constructeur de la classe GestionnaireTaches
     */
    public GestionnaireTaches() {
        this.listeTaches = new ListeTaches();
    }

    /**
     * Crée et ajoute une nouvelle tâche
     *
     * @param titre Le titre de la tâche
     * @param description La description de la tâche
     * @param priorite La priorité de la tâche (1-5)
     * @param categorie La catégorie de la tâche
     * @return true si l'ajout a réussi, false sinon
     */
    public boolean creerTache(String titre, String description, int priorite, String categorie) {
        try {
            Tache nouvelleTache = new Tache(titre, description, priorite, categorie);
            listeTaches.ajouterTache(nouvelleTache);
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("Erreur lors de la création de la tâche: " + e.getMessage());
            return false;
        }
    }

    /**
     * Affiche toutes les tâches
     */
    public void afficherToutesLesTaches() {
        listeTaches.afficherTaches();
    }

    /**
     * Supprime une tâche par son titre
     *
     * @param titre Le titre de la tâche à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean supprimerTache(String titre) {
        boolean resultat = listeTaches.supprimerTache(titre);
        if (!resultat) {
            System.out.println("Aucune tâche trouvée avec le titre: " + titre);
        } else {
            System.out.println("Tâche '" + titre + "' supprimée avec succès.");
        }
        return resultat;
    }

    /**
     * Modifie les détails d'une tâche existante
     *
     * @param titreOriginal Le titre original de la tâche à modifier
     * @param nouveauTitre Le nouveau titre (ou null pour ne pas modifier)
     * @param nouvelleDescription La nouvelle description (ou null pour ne pas modifier)
     * @param nouvellePriorite La nouvelle priorité (ou -1 pour ne pas modifier)
     * @param nouvelleCategorie La nouvelle catégorie (ou null pour ne pas modifier)
     * @return true si la modification a réussi, false sinon
     */
    public boolean modifierTache(String titreOriginal, String nouveauTitre,
                                 String nouvelleDescription, int nouvellePriorite,
                                 String nouvelleCategorie) {
        Tache tache = listeTaches.rechercheTache(titreOriginal);
        if (tache == null) {
            System.out.println("Aucune tâche trouvée avec le titre: " + titreOriginal);
            return false;
        }

        try {
            // Créer une nouvelle tâche avec les modifications
            if (nouveauTitre != null) {
                tache.setTitre(nouveauTitre);
            }

            if (nouvelleDescription != null) {
                tache.setDescription(nouvelleDescription);
            }

            if (nouvellePriorite != -1) {
                tache.setPriorite(nouvellePriorite);

                // Pour maintenir le tri par priorité, on doit supprimer et réinsérer la tâche
                listeTaches.supprimerTache(tache.getTitre());
                listeTaches.ajouterTache(tache);
            }

            if (nouvelleCategorie != null) {
                tache.setCategorie(nouvelleCategorie);
            }

            System.out.println("Tâche modifiée avec succès.");
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("Erreur lors de la modification: " + e.getMessage());
            return false;
        }
    }

    /**
     * Filtre et affiche les tâches par catégorie
     *
     * @param categorie La catégorie à filtrer
     */
    public void afficherTachesParCategorie(String categorie) {
        ListeTaches filtrees = listeTaches.filtrerParCategorie(categorie);
        System.out.println("Tâches de la catégorie '" + categorie + "':");
        filtrees.afficherTaches();
    }

    /**
     * Recherche et affiche une tâche par son titre
     *
     * @param titre Le titre de la tâche à rechercher
     * @return La tâche trouvée, null sinon
     */
    public Tache rechercherTache(String titre) {
        Tache tache = listeTaches.rechercheTache(titre);
        if (tache == null) {
            System.out.println("Aucune tâche trouvée avec le titre: " + titre);
        } else {
            System.out.println("Tâche trouvée: " + tache);
        }
        return tache;
    }

    /**
     * Retourne la liste des tâches
     *
     * @return La liste de tâches
     */
    public ListeTaches getListeTaches() {
        return listeTaches;
    }

    /**
     * Retourne le nombre de tâches
     *
     * @return Le nombre de tâches
     */
    public int getNombreTaches() {
        return listeTaches.getTaille();
    }

}
