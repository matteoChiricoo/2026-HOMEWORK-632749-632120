package diaDia;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaTest {

    @Test
    void testAddAttrezzoSingolo() {
        Stanza stanza = new Stanza("Stanza Test");
        Attrezzo attrezzo = new Attrezzo("martello", 1);
        assertTrue(stanza.addAttrezzo(attrezzo), "L'aggiunta di un attrezzo in una stanza vuota deve restituire true");
    }

    @Test
    void testAddAttrezzoPiena() {
        Stanza stanza = new Stanza("Stanza Piena");
        for (int i = 0; i < 10; i++) {
            stanza.addAttrezzo(new Attrezzo("a" + i, 1));
        }
        Attrezzo attrezzoExtra = new Attrezzo("extra", 1);
        assertFalse(stanza.addAttrezzo(attrezzoExtra), "Aggiungere un attrezzo in una stanza piena (10 attrezzi) deve restituire false");
    }

    @Test
    void testGetAttrezzoAggiunto() {
        Stanza stanza = new Stanza("Stanza Test");
        Attrezzo attrezzo = new Attrezzo("chiave", 1);
        stanza.addAttrezzo(attrezzo);
        assertEquals(attrezzo, stanza.getAttrezzo("chiave"), "L'attrezzo inserito deve essere recuperabile tramite il suo nome");
    }

    @Test
    void testGetStanzaAdiacenteEsistente() {
        Stanza centrale = new Stanza("Centrale");
        Stanza nord = new Stanza("Nord");
        centrale.impostaStanzaAdiacente("nord", nord);
        assertEquals(nord, centrale.getStanzaAdiacente("nord"), "Deve restituire la stanza impostata in quella direzione");
    }

    @Test
    void testGetStanzaAdiacenteInesistente() {
        Stanza isolata = new Stanza("Isolata");
        assertNull(isolata.getStanzaAdiacente("sud"), "Cercare in una direzione non impostata deve restituire null");
    }

    @Test
    void testGetStanzaAdiacenteSbagliata() {
        Stanza centrale = new Stanza("Centrale");
        Stanza est = new Stanza("Est");
        centrale.impostaStanzaAdiacente("est", est);
        assertNull(centrale.getStanzaAdiacente("ovest"), "Cercare in una direzione diversa da quella impostata deve restituire null");
    }
}