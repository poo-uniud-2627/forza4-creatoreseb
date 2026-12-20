package forza4;

/**
 * Sceglie sempre la prima colonna valida partendo da sinistra (0..6).
 */
public class ComputerPrimaLibera implements GiocatoreComputer {
    @Override
    public int scegliColonna(Forza4 partita) {
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (partita.isValida(c)) {
                return c;
            }
        }
        throw new IllegalStateException("Nessuna colonna valida: partita finita");
    }

    @Override
    public String getNome() {
        return "Prima libera da sinistra";
    }
}
