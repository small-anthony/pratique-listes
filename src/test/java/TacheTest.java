import cal.info.Tache;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TacheTest {
    private Tache tache;

    @BeforeEach
    public void setUp() {
        tache = new Tache("Test", "Description de test", 3, "TestCategorie");
    }

    @Test
    @DisplayName("Le constructeur devrait initialiser les valeurs correctement")
    public void testConstructeur() {
        assertEquals("Test", tache.getTitre());
        assertEquals("Description de test", tache.getDescription());
        assertEquals(3, tache.getPriorite());
        assertEquals("TestCategorie", tache.getCategorie());
    }

    @Test
    @DisplayName("setPriorite devrait valider la plage de priorité")
    public void testSetPriorite() {
        tache.setPriorite(1);
        assertEquals(1, tache.getPriorite());

        tache.setPriorite(5);
        assertEquals(5, tache.getPriorite());

        assertThrows(IllegalArgumentException.class, () -> tache.setPriorite(0));
        assertThrows(IllegalArgumentException.class, () -> tache.setPriorite(6));
    }

    @Test
    @DisplayName("setTitre devrait modifier le titre")
    public void testSetTitre() {
        tache.setTitre("NouveauTitre");
        assertEquals("NouveauTitre", tache.getTitre());
    }

    @Test
    @DisplayName("setDescription devrait modifier la description")
    public void testSetDescription() {
        tache.setDescription("Nouvelle description");
        assertEquals("Nouvelle description", tache.getDescription());
    }

    @Test
    @DisplayName("setCategorie devrait modifier la catégorie")
    public void testSetCategorie() {
        tache.setCategorie("NouvelleCategorie");
        assertEquals("NouvelleCategorie", tache.getCategorie());
    }

    @Test
    @DisplayName("toString devrait retourner une chaîne formatée")
    public void testToString() {
        String expected = "[P3] Test - Description de test (TestCategorie)";
        assertEquals(expected, tache.toString());
    }
}
