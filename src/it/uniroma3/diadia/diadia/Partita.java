package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */

public class Partita {

    private Labirinto labirinto;
    private Giocatore giocatore;
    private Stanza stanzaCorrente;
    private boolean finita;
    
    public Partita() {
        this.labirinto = new Labirinto();
        this.giocatore = new Giocatore();
        this.stanzaCorrente = this.labirinto.getEntrata();
        this.finita = false;
    }

    public Stanza getStanzaCorrente() {
        return this.stanzaCorrente;
    }

    public void setStanzaCorrente(Stanza stanzaCorrente) {
        this.stanzaCorrente = stanzaCorrente;
    }

    public Giocatore getGiocatore() {
        return this.giocatore;
    }

    public Labirinto getLabirinto() {
        return this.labirinto;
    }
    public int getCfu() {
        return this.giocatore.getCfu();
    }

    public void setCfu(int cfu) {
        this.giocatore.setCfu(cfu);		
    }	

    public boolean vinta() {
        return this.getStanzaCorrente() == this.labirinto.getUscita();
    }
    public boolean isFinita() {
        return finita || vinta() || (this.giocatore.getCfu() == 0);
    }

    public void setFinita() {
        this.finita = true;
    }
}