import cal.info.GestionnaireTaches;
import cal.info.Tache;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GestionnaireTachesTest {
    private GestionnaireTaches gestionnaire;

    @BeforeEach
    public void setUp() {
        gestionnaire = new GestionnaireTaches();
    }

    @Test
    @DisplayName("creerTache devrait ajouter une nouvelle tâche")
    public void testCreerTache() {
        // Création d'une tâche valide
        boolean resultat = gestionnaire.creerTache("Nouvelle tâche", "Description", 2, "Test");
        assertTrue(resultat);
        assertEquals(1, gestionnaire.getNombreTaches());

        // Vérifier que la tâche a été ajoutée
        Tache tache = gestionnaire.rechercherTache("Nouvelle tâche");
        assertNotNull(tache);
        assertEquals("Nouvelle tâche", tache.getTitre());

        // Création d'une tâche avec priorité invalide
        resultat = gestionnaire.creerTache("Tâche invalide", "Description", 6, "Test");
        assertFalse(resultat);
        assertEquals(1, gestionnaire.getNombreTaches()); // La tâche ne devrait pas être ajoutée
    }

    @Test
    @DisplayName("supprimerTache devrait supprimer une tâche existante")
    public void testSupprimerTache() {
        gestionnaire.creerTache("Tâche à supprimer", "Description", 3, "Test");
        assertEquals(1, gestionnaire.getNombreTaches());

        // Supprimer une tâche existante
        boolean resultat = gestionnaire.supprimerTache("Tâche à supprimer");
        assertTrue(resultat);
        assertEquals(0, gestionnaire.getNombreTaches());

        // Tenter de supprimer une tâche inexistante
        resultat = gestionnaire.supprimerTache("Tâche inexistante");
        assertFalse(resultat);
    }

    @Test
    @DisplayName("modifierTache devrait modifier une tâche existante")
    public void testModifierTache() {
        gestionnaire.creerTache("Tâche initiale", "Description initiale", 3, "Catégorie initiale");

        // Modifier tous les champs
        boolean resultat = gestionnaire.modifierTache(
                "Tâche initiale",
                "Tâche modifiée",
                "Description modifiée",
                1,
                "Catégorie modifiée"
        );

        assertTrue(resultat);

        // Vérifier les modifications
        Tache tache = gestionnaire.rechercherTache("Tâche modifiée");
        assertNotNull(tache);
        assertEquals("Tâche modifiée", tache.getTitre());
        assertEquals("Description modifiée", tache.getDescription());
        assertEquals(1, tache.getPriorite());
        assertEquals("Catégorie modifiée", tache.getCategorie());

        // Vérifier que l'ancienne tâche n'existe plus
        Tache ancienneTache = gestionnaire.rechercherTache("Tâche initiale");
        assertNull(ancienneTache);

        // Modification partielle (seulement la priorité)
        resultat = gestionnaire.modifierTache(
                "Tâche modifiée",
                null,  // pas de changement de titre
                null,  // pas de changement de description
                2,     // nouvelle priorité
                null   // pas de changement de catégorie
        );

        assertTrue(resultat);

        // Vérifier la modification de priorité
        tache = gestionnaire.rechercherTache("Tâche modifiée");
        assertEquals(2, tache.getPriorite());

        // Tenter de modifier une tâche inexistante
        resultat = gestionnaire.modifierTache(
                "Tâche inexistante",
                "Nouveau titre",
                "Nouvelle description",
                4,
                "Nouvelle catégorie"
        );

        assertFalse(resultat);
    }

    @Test
    @DisplayName("rechercherTache devrait trouver une tâche existante")
    public void testRechercherTache() {
        gestionnaire.creerTache("Tâche recherchée", "Description", 2, "Test");

        // Recherche d'une tâche existante
        Tache tache = gestionnaire.rechercherTache("Tâche recherchée");
        assertNotNull(tache);
        assertEquals("Tâche recherchée", tache.getTitre());

        // Recherche d'une tâche inexistante
        tache = gestionnaire.rechercherTache("Tâche inexistante");
        assertNull(tache);
    }

    @Test
    @DisplayName("getNombreTaches devrait retourner le nombre de tâches")
    public void testGetNombreTaches() {
        assertEquals(0, gestionnaire.getNombreTaches());

        gestionnaire.creerTache("Tâche 1", "Description 1", 1, "Test");
        assertEquals(1, gestionnaire.getNombreTaches());

        gestionnaire.creerTache("Tâche 2", "Description 2", 2, "Test");
        assertEquals(2, gestionnaire.getNombreTaches());

        gestionnaire.supprimerTache("Tâche 1");
        assertEquals(1, gestionnaire.getNombreTaches());
    }

}
