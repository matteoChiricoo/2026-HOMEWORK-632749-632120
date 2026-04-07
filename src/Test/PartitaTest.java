package diaDia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;

class PartitaTest {

    @Test
    void testVintaInizioPartita() {
        Partita partita = new Partita();
        assertFalse(partita.vinta(), "All'inizio della partita il gioco non deve risultare vinto");
    }

    @Test
    void testVintaNellaStanzaVincente() {
        Partita partita = new Partita();
        Stanza stanzaVincente = partita.getLabirinto().getUscita();
        partita.setStanzaCorrente(stanzaVincente);
        assertTrue(partita.vinta(), "La partita deve risultare vinta se ci si trova nella stanza vincente");
    }

    @Test
    void testVintaStanzaSbagliata() {
        Partita partita = new Partita();
        Stanza stanzaSbagliata = new Stanza("Ripostiglio");
        partita.setStanzaCorrente(stanzaSbagliata);
        assertFalse(partita.vinta(), "La partita non è vinta se si è in una stanza che non è quella finale");
    }

    @Test
    void testIsFinitaInizioPartita() {
        Partita partita = new Partita();
        assertFalse(partita.isFinita(), "All'inizio la partita non deve risultare finita");
    }

    @Test
    void testIsFinitaCfuEsauriti() {
        Partita partita = new Partita();
        partita.setCfu(0);
        assertTrue(partita.isFinita(), "La partita finisce quando i CFU arrivano a zero");
    }

    @Test
    void testIsFinitaChiusuraManuale() {
        Partita partita = new Partita();
        partita.setFinita();
        assertTrue(partita.isFinita(), "La partita risulta finita se viene invocato setFinita()");
    }
}
