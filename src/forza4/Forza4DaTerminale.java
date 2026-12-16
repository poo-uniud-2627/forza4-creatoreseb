// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import java.util.Scanner;

/**
 * Forza 4 nel terminale, in due sulla stessa tastiera: a turno si scrive il numero di una colonna,
 * da 0 a 6, e Invio. Funziona quando Forza4 è scritta. R è un disco rosso, G uno giallo.
 */
public class Forza4DaTerminale {

    private static final int RIGHE = 6;
    private static final int COLONNE = 7;

    public static void main(String[] args) {
        Forza4 partita = new Forza4();
        Scanner tastiera = new Scanner(System.in);
        while (!partita.isFinita()) {
            stampa(partita);
            System.out.print("Tocca a " + partita.getTurno() + ": colonna da 0 a 6: ");
            int colonna = tastiera.nextInt();
            if (!partita.isValida(colonna)) {
                System.out.println("Non si può giocare in quella colonna: di nuovo.");
                continue;
            }
            partita.gioca(colonna);
        }
        stampa(partita);
        System.out.println(partita.getVincitore() == null ? "Pari." : "Ha vinto " + partita.getVincitore() + ".");
    }

    /** La griglia, con la riga in alto per prima (la riga 0 è quella in basso). */
    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int r = RIGHE - 1; r >= 0; r--) {
            StringBuilder riga = new StringBuilder("|");
            for (int c = 0; c < COLONNE; c++) {
                Disco d = partita.get(r, c);
                riga.append(d == null ? " . " : d == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(riga.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}
