package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * sceglie una colonna valida a caso
 */
public class ComputerCasuale implements GiocatoreComputer {
    private final Random random = new Random();

    @Override
    public int scegliColonna(Forza4 partita) {
        List<Integer> valide = new ArrayList<>();
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (partita.isValida(c)) {
                valide.add(c);
            }
        }
        if (valide.isEmpty()) {
            throw new IllegalStateException("Nessuna colonna valida: partita finita");
        }
        return valide.get(random.nextInt(valide.size()));
    }

    @Override
    public String getNome() {
        return "Casuale";
    }
}
