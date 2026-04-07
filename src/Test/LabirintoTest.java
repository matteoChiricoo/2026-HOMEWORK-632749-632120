package diaDia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Labirinto;

class LabirintoTest {

    @Test
    void testEntrataNonNulla() {
        Labirinto labirinto = new Labirinto();
        assertNotNull(labirinto.getEntrata(), "Il labirinto deve avere una stanza iniziale impostata");
    }

    @Test
    void testUscitaNonNulla() {
        Labirinto labirinto = new Labirinto();
        assertNotNull(labirinto.getUscita(), "Il labirinto deve avere una stanza finale impostata");
    }
}
