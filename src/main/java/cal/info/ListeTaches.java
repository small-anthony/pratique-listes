package cal.info;

import java.util.ArrayList;
import java.util.List;

public class ListeTaches {

    private NoeudTache tete; // head en anglais
    private int taille;

    /**
     * Constructeur de la classe ListeTaches
     */
    public ListeTaches() {
        this.tete = null;
        this.taille = 0;
    }

    // Méthodes à compléter:
    // - obtenirToutesLesTaches()
    // - ajouterTache(Tache tache) // Ajoute selon la priorité
    // - supprimerTache(String titre)
    // - filtrerParCategorie(String categorie)


    /**
     * Vérifie si la liste est vide
     *
     * @return true si la liste est vide, false sinon
     */
    public boolean estVide() {
        return tete == null;
    }

    /**
     * Retourne la taille de la liste
     *
     * @return Le nombre de tâches dans la liste
     */
    public int getTaille() {
        return taille;
    }

    /**
     * Retourne toutes les tâches sous forme de liste
     *
     * @return Liste de toutes les tâches
     */
    public List<Tache> obtenirToutesLesTaches() {
        List<Tache> taches = new ArrayList<>();
        NoeudTache courant = tete;

        //TODO Ton code ici

        return taches;
    }


    /**
     * Affiche toutes les tâches de la liste
     */
    public void afficherTaches() {
        if (tete == null) {
            System.out.println("Aucune tâche dans la liste.");
            return;
        }

        NoeudTache courant = tete;
        int compteur = 1;

        System.out.println("Liste des tâches (" + taille + "):");
        System.out.println("----------------------------");

        while (courant != null) {
            System.out.println(compteur + ". " + courant.getTache());
            courant = courant.getSuivant();
            compteur++;
        }

        System.out.println("----------------------------");
    }

    /**
     * Recherche une tâche par son titre
     *
     * @param titre Le titre de la tâche recherchée
     * @return La tâche trouvée, null sinon
     */
    public Tache rechercheTache(String titre) {
        NoeudTache courant = tete;

        while (courant != null) {
            if (courant.getTache().getTitre().equalsIgnoreCase(titre)) {
                return courant.getTache();
            }
            courant = courant.getSuivant();
        }

        return null; // Tâche non trouvée
    }

    /**
     * Ajoute une tâche à la liste en respectant l'ordre de priorité
     *
     * @param tache La tâche à ajouter
     */
    public void ajouterTache(Tache tache) {
        NoeudTache nouveauNoeud = new NoeudTache(tache);

        // Cas 1: Liste vide ou nouvelle tâche a une priorité plus élevée que la tête
        if (tete == null || tache.getPriorite() < tete.getTache().getPriorite()) {
            // TODO Votre code ici

        } else {
            // Cas 2: Insérer la tâche au bon endroit selon la priorité
            NoeudTache courant = tete;

            // Trouver le bon emplacement selon la priorité
            // TODO Votre code ici

            // Insérer après le noeud courant
            // TODO Votre code ici

        }

        // TODO N'oubliez pas la taille
    }



    /**
     * Supprime une tâche de la liste en fonction de son titre
     *
     * @param titre Le titre de la tâche à supprimer
     * @return true si la tâche a été supprimée, false sinon
     */
    public boolean supprimerTache(String titre) {
        if (tete == null) {
            // TODO true or false ?
            return false;
        }

        // Cas spécial: la tête contient la tâche à supprimer
        if (tete.getTache().getTitre().equalsIgnoreCase(titre)) {
            // TODO Votre code ici


            // TODO true or false ?
            return true;
        }

        // TODO : Big Time
        // Parcourir la liste pour trouver la tâche à supprimer
        // Tâche trouvée, on la supprime en modifiant les pointeurs
        // (N'oubliez pas de modifier la taille
        // et de retourner un boolean apres la suppressions)


        return false; // Tâche non trouvée
    }



    /**
     * Filtre les tâches par catégorie
     *
     * @param categorie La catégorie à filtrer
     * @return Une liste de tâches de la catégorie spécifiée
     */
    public ListeTaches filtrerParCategorie(String categorie) {
        ListeTaches listeFiltrée = new ListeTaches();
        //TODO Votre code ici

        return listeFiltrée;
    }

}
