package diaDia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

class BorsaTest {

    @Test
    void testAddAttrezzoPesoConsentito() {
        Borsa borsa = new Borsa(10);
        Attrezzo martello = new Attrezzo("martello", 5);
        assertTrue(borsa.addAttrezzo(martello), "Deve aggiungere l'attrezzo se il peso non supera il massimo");
    }

    @Test
    void testAddAttrezzoPesoEccessivo() {
        Borsa borsa = new Borsa(10);
        Attrezzo incudine = new Attrezzo("incudine", 15);
        assertFalse(borsa.addAttrezzo(incudine), "Non deve aggiungere un attrezzo che supera il peso massimo della borsa");
    }

    @Test
    void testGetPesoTotale() {
        Borsa borsa = new Borsa(10);
        borsa.addAttrezzo(new Attrezzo("a1", 3));
        borsa.addAttrezzo(new Attrezzo("a2", 4));
        assertEquals(7, borsa.getPeso(), "Il peso totale deve essere la somma dei pesi degli attrezzi nella borsa");
    }
}