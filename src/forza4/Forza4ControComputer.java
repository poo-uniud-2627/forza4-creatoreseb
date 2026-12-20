package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Forza 4 nel terminale: la persona (ROSSO) gioca contro il computer (GIALLO)
 */
public class Forza4ControComputer {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Forza4 partita = new Forza4();
        List<String> cronaca = new ArrayList<>();

        GiocatoreComputer[] avversari = {
            new ComputerPrimaLibera(),
            new ComputerCasuale(),
            new ComputerDistratto(new ComputerPrimaLibera())
        };

        System.out.println("=== Forza 4 contro il computer ===");
        System.out.println("Scegli l'avversario:");
        for (int i = 0; i < avversari.length; i++) {
            System.out.println((i + 1) + ". " + avversari[i].getNome());
        }

        int scelta = -1;
        while (scelta < 1 || scelta > avversari.length) {
            System.out.print("Inserisci il numero (1-" + avversari.length + "): ");
            if (in.hasNextInt()) {
                scelta = in.nextInt();
            } else {
                in.next(); // scarta input non valido
            }
        }
        GiocatoreComputer computer = avversari[scelta - 1];
        System.out.println("Giochi (ROSSO) contro: " + computer.getNome());
        stampaGriglia(partita);

        while (!partita.isFinita()) {
            Disco turno = partita.getTurno();
            int colonna;

            if (turno == Disco.ROSSO) {
                colonna = leggiColonnaUtente(in, partita);
            } else {
                colonna = computer.scegliColonna(partita);
                System.out.println("Il computer (GIALLO) gioca nella colonna " + colonna);
            }

            partita.gioca(colonna);
            cronaca.add(turno + " -> colonna " + colonna);
            stampaGriglia(partita);
        }

        System.out.println("=== Partita finita ===");
        if (partita.getVincitore() == null) {
            System.out.println("Pareggio!");
        } else {
            System.out.println("Ha vinto: " + partita.getVincitore());
        }

        System.out.println("\n=== Cronaca della partita ===");
        for (int i = 0; i < cronaca.size(); i++) {
            System.out.println((i + 1) + ". " + cronaca.get(i));
        }

        in.close();
    }

    private static int leggiColonnaUtente(Scanner in, Forza4 partita) {
        while (true) {
            System.out.print("Tocca a te (ROSSO). Scegli colonna (0-" + (Forza4.COLONNE - 1) + "): ");
            if (!in.hasNextInt()) {
                in.next();
                System.out.println("Inserisci un numero intero.");
                continue;
            }
            int c = in.nextInt();
            if (partita.isValida(c)) {
                return c;
            }
            System.out.println("Colonna non valida o piena, riprova.");
        }
    }

    private static void stampaGriglia(Forza4 partita) {
        System.out.println();
        for (int r = Forza4.RIGHE - 1; r >= 0; r--) {
            System.out.print("|");
            for (int c = 0; c < Forza4.COLONNE; c++) {
                Disco d = partita.get(r, c);
                if (d == null) {
                    System.out.print(" . ");
                } else if (d == Disco.ROSSO) {
                    System.out.print(" R ");
                } else {
                    System.out.print(" G ");
                }
            }
            System.out.println("|");
        }
        System.out.println("  0  1  2  3  4  5  6");
        System.out.println();
    }
}
