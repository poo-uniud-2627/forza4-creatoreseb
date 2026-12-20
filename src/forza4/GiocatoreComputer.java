package forza4;

/**
 * Un giocatore automatico di Forza 4: sceglie solo una colonna valida, senza modificare la partita
 */
public interface GiocatoreComputer {
    int scegliColonna(Forza4 partita);
    String getNome();
}
