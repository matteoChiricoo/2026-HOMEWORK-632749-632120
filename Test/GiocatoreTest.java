package diaDia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.giocatore.Giocatore;

class GiocatoreTest {

    @Test
    void testCfuIniziali() {
        Giocatore giocatore = new Giocatore();
        assertEquals(20, giocatore.getCfu(), "Il giocatore deve iniziare con 20 CFU di default");
    }

    @Test
    void testBorsaEsistente() {
        Giocatore giocatore = new Giocatore();
        assertNotNull(giocatore.getBorsa(), "Il giocatore deve essere istanziato con una borsa assegnata");
    }
}