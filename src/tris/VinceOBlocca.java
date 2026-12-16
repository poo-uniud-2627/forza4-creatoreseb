// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 8: una soluzione del docente.
package tris;

import griglia.Griglia;
import java.util.ArrayList;
import java.util.List;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno io = partita.getTurno();
        List<Mossa> valide = mosseValide(partita);
        for (Mossa m : valide) {
            if (vinceLaPartita(partita, m, io)) return m;
        }
        for (Mossa m : valide) {
            if (vinceIlPiccolo(partita, m, io)) return m;
        }
        for (Mossa m : valide) {
            if (vinceIlPiccolo(partita, m, io.altro())) return m;
        }
        return valide.get(0);
    }

    /** Le mosse valide adesso, nell'ordine rigaGrande, colonnaGrande, riga, colonna. */
    private static List<Mossa> mosseValide(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) valide.add(new Mossa(rg, cg, r, c));
                    }
                }
            }
        }
        return valide;
    }

    /** Vero se il segno, messo nella casella della mossa, fa tris in quel tris piccolo. Su una copia: la partita non cambia. */
    private static boolean vinceIlPiccolo(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> piccola = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if (s != null) piccola.metti(r, c, s);
            }
        }
        piccola.metti(m.riga(), m.colonna(), segno);
        return piccola.tris() == segno;
    }

    /** Vero se la mossa vince il tris piccolo e, con quello, tre tris piccoli in fila. */
    private static boolean vinceLaPartita(UltimateTris partita, Mossa m, Segno segno) {
        if (!vinceIlPiccolo(partita, m, segno)) return false;
        Griglia<Segno> vinti = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno v = partita.getVincitore(rg, cg);
                if (v != null) vinti.metti(rg, cg, v);
            }
        }
        vinti.metti(m.rigaGrande(), m.colonnaGrande(), segno);
        return vinti.tris() == segno;
    }
}
