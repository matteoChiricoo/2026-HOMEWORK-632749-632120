package it.uniroma3.diadia;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;
/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il metodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 * (da un'idea di Michael Kolling and David J. Barnes) 
 * * @version base
 */
public class DiaDia {
	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

	private Partita partita;
	private IOConsole console;

	public DiaDia(IOConsole console) {
		this.partita = new Partita();
		this.console = console;
	}

	public void gioca() {
		String istruzione; 
		this.console.mostraMessaggio(MESSAGGIO_BENVENUTO);
		
		do {
			istruzione = this.console.leggiRiga();
		} while (!processaIstruzione(istruzione));
	}   

	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);

		if (comandoDaEseguire.getNome().equals("fine")) {
			this.fine(); 
			return true;
		} else if (comandoDaEseguire.getNome().equals("vai"))
			this.vai(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("aiuto"))
			this.aiuto();
		else if (comandoDaEseguire.getNome().equals("prendi"))
			this.prendi(comandoDaEseguire.getParametro());
		else if (comandoDaEseguire.getNome().equals("posa"))
			this.posa(comandoDaEseguire.getParametro());
		else
			this.console.mostraMessaggio("Comando sconosciuto");
			
		if (this.partita.vinta()) {
			this.console.mostraMessaggio("Hai vinto!");
			return true;
		} else
			return false;
	}


	private void aiuto() {
		StringBuilder risultato = new StringBuilder();
		for(int i=0; i< elencoComandi.length; i++) {
			risultato.append(elencoComandi[i]).append(" ");
		}
		this.console.mostraMessaggio(risultato.toString());
	}
	
	private void vai(String direzione) {
		if(direzione==null) {
			this.console.mostraMessaggio("Dove vuoi andare ?");
			return;
		}
		
		Stanza prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);
		
		if (prossimaStanza == null)
			this.console.mostraMessaggio("Direzione inesistente");
		else {
			this.partita.setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getCfu();
			this.partita.setCfu(cfu - 1);
		}
		this.console.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
	}
	
	private void prendi(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.console.mostraMessaggio("Cosa vuoi prendere? Specifica un attrezzo.");
			return;
		}
		
		Stanza stanzaCorrente = this.partita.getStanzaCorrente();
		Attrezzo attrezzoCercato = stanzaCorrente.getAttrezzo(nomeAttrezzo);
		
		if (attrezzoCercato != null) {
			if (this.partita.getGiocatore().getBorsa().addAttrezzo(attrezzoCercato)) {
				stanzaCorrente.removeAttrezzo(attrezzoCercato);
				this.console.mostraMessaggio("Hai preso: " + nomeAttrezzo);
			} else {
				this.console.mostraMessaggio("La borsa e' troppo pesante o piena per contenere questo attrezzo!");
			}
		} else {
			this.console.mostraMessaggio("L'attrezzo '" + nomeAttrezzo + "' non e' in questa stanza.");
		}
	}

	private void posa(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.console.mostraMessaggio("Cosa vuoi posare? Specifica un attrezzo.");
			return;
		}
		
		Borsa borsa = this.partita.getGiocatore().getBorsa();
		Attrezzo attrezzoDaPosare = borsa.getAttrezzo(nomeAttrezzo); 
		
		if (attrezzoDaPosare != null) {
			if (this.partita.getStanzaCorrente().addAttrezzo(attrezzoDaPosare)) {
				borsa.removeAttrezzo(nomeAttrezzo);
				this.console.mostraMessaggio("Hai posato: " + nomeAttrezzo);
			} else {
				this.console.mostraMessaggio("Non c'e' piu' spazio in questa stanza per posare attrezzi.");
			}
		} else {
			this.console.mostraMessaggio("Non hai un attrezzo chiamato '" + nomeAttrezzo + "' nella borsa.");
		}
	}

	private void fine() {
		this.console.mostraMessaggio("Grazie di aver giocato!");  
	}

	public static void main(String[] argc) {
		IOConsole console = new IOConsole();
		DiaDia gioco = new DiaDia(console);
		gioco.gioca();
	}
}