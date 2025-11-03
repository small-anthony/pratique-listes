import cal.info.ListeTaches;
import cal.info.Tache;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ListeTachesTest {

    private ListeTaches liste;
    private Tache tache1, tache2, tache3;

    @BeforeEach
    public void setUp() {
        liste = new ListeTaches();
        tache1 = new Tache("Tâche 1", "Description 1", 1, "Catégorie A");
        tache2 = new Tache("Tâche 2", "Description 2", 2, "Catégorie B");
        tache3 = new Tache("Tâche 3", "Description 3", 3, "Catégorie A");
    }

    @Test
    @DisplayName("estVide devrait retourner true pour une nouvelle liste")
    public void testEstVideNouveauListe() {
        assertTrue(liste.estVide());
        assertEquals(0, liste.getTaille());
    }

    @Test
    @DisplayName("ajouterTache devrait ajouter des tâches en respectant l'ordre de priorité")
    public void testAjouterTacheOrdre() {
        // Ajout dans l'ordre inverse de priorité
        liste.ajouterTache(tache3); // Priorité 3
        liste.ajouterTache(tache2); // Priorité 2
        liste.ajouterTache(tache1); // Priorité 1

        assertEquals(3, liste.getTaille());

        // Vérifier l'ordre (priorité 1 en premier)
        List<Tache> taches = liste.obtenirToutesLesTaches();
        assertEquals(tache1, taches.get(0)); // Priorité 1 en premier
        assertEquals(tache2, taches.get(1)); // Priorité 2 en deuxième
        assertEquals(tache3, taches.get(2)); // Priorité 3 en dernier
    }

    @Test
    @DisplayName("supprimerTache devrait supprimer une tâche existante")
    public void testSupprimerTache() {
        liste.ajouterTache(tache1);
        liste.ajouterTache(tache2);

        assertEquals(2, liste.getTaille());

        // Supprimer une tâche existante
        boolean resultat = liste.supprimerTache("Tâche 1");
        assertTrue(resultat);
        assertEquals(1, liste.getTaille());

        // Vérifier que la tâche a bien été supprimée
        List<Tache> taches = liste.obtenirToutesLesTaches();
        assertEquals(tache2, taches.get(0));

        // Tenter de supprimer une tâche inexistante
        resultat = liste.supprimerTache("Tâche inexistante");
        assertFalse(resultat);
        assertEquals(1, liste.getTaille());
    }

    @Test
    @DisplayName("rechercheTache devrait trouver une tâche existante")
    public void testRechercheTache() {
        liste.ajouterTache(tache1);
        liste.ajouterTache(tache2);

        // Recherche d'une tâche existante
        Tache trouvee = liste.rechercheTache("Tâche 1");
        assertNotNull(trouvee);
        assertEquals(tache1, trouvee);

        // Recherche d'une tâche inexistante
        trouvee = liste.rechercheTache("Tâche inexistante");
        assertNull(trouvee);
    }

    @Test
    @DisplayName("filtrerParCategorie devrait retourner les tâches de la catégorie demandée")
    public void testFiltrerParCategorie() {
        liste.ajouterTache(tache1); // Catégorie A
        liste.ajouterTache(tache2); // Catégorie B
        liste.ajouterTache(tache3); // Catégorie A

        ListeTaches filtrees = liste.filtrerParCategorie("Catégorie A");
        assertEquals(2, filtrees.getTaille());

        List<Tache> taches = filtrees.obtenirToutesLesTaches();
        assertTrue(taches.contains(tache1));
        assertTrue(taches.contains(tache3));
        assertFalse(taches.contains(tache2));

        // Catégorie inexistante
        filtrees = liste.filtrerParCategorie("Catégorie inexistante");
        assertEquals(0, filtrees.getTaille());
    }

    @Test
    @DisplayName("obtenirToutesLesTaches devrait retourner toutes les tâches")
    public void testObtenirToutesLesTaches() {
        liste.ajouterTache(tache1);
        liste.ajouterTache(tache2);
        liste.ajouterTache(tache3);

        List<Tache> taches = liste.obtenirToutesLesTaches();
        assertEquals(3, taches.size());
        assertTrue(taches.contains(tache1));
        assertTrue(taches.contains(tache2));
        assertTrue(taches.contains(tache3));
    }


}
