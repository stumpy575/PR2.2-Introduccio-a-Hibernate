package com.project;

import java.io.File;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CiutatCiutadaTest {

    @BeforeAll
    static void crearDirectoriData() {
        new File(System.getProperty("user.dir") + "/data/").mkdirs();
    }

    @BeforeEach
    void setUp() {
        Manager.createSessionFactory();
    }

    @AfterEach
    void tearDown() {
        Manager.close();
    }

    @Test
    void addCiutatAssignaIdIEsDesa() {
        Ciutat c = Manager.addCiutat("Sant Boi", "Catalunya", 100000);

        assertNotNull(c.getCiutatId());
        List<Ciutat> ciutats = Manager.listCollection(Ciutat.class, "");
        assertEquals(1, ciutats.size());
        assertEquals("Sant Boi", ciutats.get(0).getNom());
    }

    @Test
    void addCiutadaSenseCiutat() {
        Ciutada a = Manager.addCiutada("Mireia", "Galimany", 30);

        assertNotNull(a.getCiutadaId());
        List<Ciutada> ciutadans = Manager.listCollection(Ciutada.class, "");
        assertEquals(1, ciutadans.size());
        assertNull(ciutadans.get(0).getCiutat());
    }

    @Test
    void updateCiutatAssignaCiutadans() {
        Ciutat c = Manager.addCiutat("Sant Boi", "Catalunya", 100000);
        Ciutada a = Manager.addCiutada("Mireia", "Galimany", 30);
        Ciutada b = Manager.addCiutada("Maria", "Luna", 40);

        Manager.updateCiutat(c.getCiutatId(), "Sant Boi", "Catalunya", 100000, Set.of(a, b));

        Ciutat carregada = Manager.getCiutatWithCiutadans(c.getCiutatId());
        assertEquals(2, carregada.getCiutadans().size());
        for (Ciutada ciutada : Manager.listCollection(Ciutada.class, "")) {
            assertEquals("Sant Boi", ciutada.getCiutat().getNom());
        }
    }

    @Test
    void updateCiutadaCanviaDades() {
        Ciutada a = Manager.addCiutada("Mireia", "Galimany", 30);

        Manager.updateCiutada(a.getCiutadaId(), "Mireia Teresa", "Galimany", 31);

        List<Ciutada> res = Manager.listCollection(Ciutada.class, "e.nom = 'Mireia Teresa'");
        assertEquals(1, res.size());
        assertEquals(31, res.get(0).getEdat());
    }

    @Test
    void listCollectionAmbFiltre() {
        Manager.addCiutada("Mireia", "Galimany", 30);
        Manager.addCiutada("Maria", "Luna", 40);
        Manager.addCiutada("Santiago", "Cruz", 50);

        List<Ciutada> majorsDe35 = Manager.listCollection(Ciutada.class, "e.edat > 35");
        assertEquals(2, majorsDe35.size());
    }

    @Test
    void deleteCiutatEsborraElsSeusCiutadans() {
        Ciutat c = Manager.addCiutat("Sant Boi", "Catalunya", 100000);
        Ciutada a = Manager.addCiutada("Mireia", "Galimany", 30);
        Manager.updateCiutat(c.getCiutatId(), "Sant Boi", "Catalunya", 100000, Set.of(a));

        Manager.delete(Ciutat.class, c.getCiutatId());

        assertTrue(Manager.listCollection(Ciutat.class, "").isEmpty());
        assertTrue(Manager.listCollection(Ciutada.class, "").isEmpty());
    }

    @Test
    void deleteCiutadaNoEsborraLaCiutat() {
        Ciutat c = Manager.addCiutat("Sant Boi", "Catalunya", 100000);
        Ciutada a = Manager.addCiutada("Mireia", "Galimany", 30);
        Manager.updateCiutat(c.getCiutatId(), "Sant Boi", "Catalunya", 100000, Set.of(a));

        Manager.delete(Ciutada.class, a.getCiutadaId());

        assertEquals(1, Manager.listCollection(Ciutat.class, "").size());
        assertTrue(Manager.getCiutatWithCiutadans(c.getCiutatId()).getCiutadans().isEmpty());
    }
}
