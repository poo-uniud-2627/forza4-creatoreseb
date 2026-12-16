// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/**
 * I test ufficiali della consegna 9: il contratto scritto nei commenti di Forza4.
 * Una partita si scrive come la lista delle colonne giocate, a turno, cominciando da ROSSO.
 * Le due partite lunghe (pari, e vinta all'ultima mossa) sono state trovate con un programma che
 * prova le mosse: ogni mossa è valida, e nessuno fa quattro in fila prima della fine.
 *
 * Tre cose di Java che a lezione non si sono viste, usate qui solo come aiuto:
 * - int... colonne: il metodo accetta quanti numeri si vuole, separati da virgole; dentro è un int[];
 * - Arrays.copyOf(a, n): un array nuovo con i primi n elementi di a;
 * - StringBuilder: un testo che si costruisce un pezzo alla volta (append), poi toString().
 * Le dimensioni della griglia sono scritte qui (6 e 7), non prese da Forza4.
 */
class Forza4Test {

    private static final int RIGHE = 6;
    private static final int COLONNE = 7;

    /** Gioca le colonne, una dopo l'altra (ognuna deve essere valida). */
    private static Forza4 gioca(int... colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            assertTrue(p.isValida(c), "la colonna " + c + " deve essere valida");
            p.gioca(c);
        }
        return p;
    }

    /** La griglia come testo, una riga per riga della griglia: serve a dire «la partita non è cambiata». */
    private static String griglia(Forza4 p) {
        StringBuilder s = new StringBuilder();
        for (int r = RIGHE - 1; r >= 0; r--) {
            for (int c = 0; c < COLONNE; c++) {
                Disco d = p.get(r, c);
                s.append(d == null ? '.' : d == Disco.ROSSO ? 'R' : 'G');
            }
            s.append('\n');
        }
        return s.toString();
    }

    // una partita pari: 42 mosse, nessuno fa quattro in fila
    private static final int[] PARI = {4, 1, 6, 2, 1, 0, 1, 4, 4, 2, 4, 1, 3, 6, 3, 3, 1, 0, 4, 6, 6, 1,
                                       2, 3, 2, 3, 2, 2, 6, 5, 5, 0, 5, 4, 6, 5, 5, 5, 0, 0, 3, 0};
    // la stessa, con le ultime due mosse scambiate: la 42esima (di GIALLO) riempie la griglia e fa quattro in fila
    private static final int[] ULTIMA_VINCE = {4, 1, 6, 2, 1, 0, 1, 4, 4, 2, 4, 1, 3, 6, 3, 3, 1, 0, 4, 6, 6, 1,
                                               2, 3, 2, 3, 2, 2, 6, 5, 5, 0, 5, 4, 6, 5, 5, 5, 0, 0, 0, 3};

    // ---------------------------------------------------------------- la partita nuova, e il turno

    @Test
    void partitaNuova() {
        Forza4 p = new Forza4();
        for (int r = 0; r < RIGHE; r++) {
            for (int c = 0; c < COLONNE; c++) {
                assertNull(p.get(r, c), "all'inizio tutte le caselle sono vuote");
            }
        }
        assertEquals(Disco.ROSSO, p.getTurno(), "comincia ROSSO");
        assertFalse(p.isFinita());
        assertNull(p.getVincitore());
    }

    @Test
    void ilTurnoPassaAllAltro() {
        Forza4 p = new Forza4();
        p.gioca(3);
        assertEquals(Disco.GIALLO, p.getTurno());
        p.gioca(3);
        assertEquals(Disco.ROSSO, p.getTurno());
        p.gioca(5);
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // ---------------------------------------------------------------- dove cade il disco (la riga 0 è in basso)

    @Test
    void ilPrimoDiscoCadeInBasso() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(3), "in una colonna vuota il disco si ferma nella riga 0, quella in basso");
        assertEquals(Disco.ROSSO, p.get(0, 3));
        assertNull(p.get(1, 3));
        assertNull(p.get(5, 3), "la riga 5 è quella in alto");
    }

    @Test
    void iDischiSiImpilano() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(2));
        assertEquals(1, p.gioca(2));
        assertEquals(2, p.gioca(2));
        assertEquals(0, p.gioca(4), "un'altra colonna parte dalla riga 0");
        assertEquals(Disco.ROSSO, p.get(0, 2));
        assertEquals(Disco.GIALLO, p.get(1, 2));
        assertEquals(Disco.ROSSO, p.get(2, 2));
        assertEquals(Disco.GIALLO, p.get(0, 4));
    }

    @Test
    void leColonneAiBordi() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(0));
        assertEquals(0, p.gioca(6));
        assertEquals(Disco.ROSSO, p.get(0, 0));
        assertEquals(Disco.GIALLO, p.get(0, 6));
    }

    @Test
    void laColonnaFinoInCima() {
        Forza4 p = new Forza4();
        for (int r = 0; r < RIGHE; r++) {
            assertTrue(p.isValida(1));
            assertEquals(r, p.gioca(1), "il disco numero " + (r + 1) + " si ferma nella riga " + r);
        }
        assertEquals(Disco.GIALLO, p.get(5, 1), "il sesto disco, di GIALLO, sta nella riga 5, in alto");
    }

    // ---------------------------------------------------------------- le mosse che non si possono fare

    @Test
    void getFuoriDallaGriglia() {
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.get(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> p.get(6, 0));
        assertThrows(IllegalArgumentException.class, () -> p.get(0, -1));
        assertThrows(IllegalArgumentException.class, () -> p.get(0, 7));
    }

    @Test
    void isValidaConUnaColonnaCheNonEsiste() {
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1), "non lancia: è falso");
        assertFalse(p.isValida(7), "non lancia: è falso");
        assertTrue(p.isValida(0));
        assertTrue(p.isValida(6));
    }

    @Test
    void giocaInUnaColonnaCheNonEsiste() {
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.gioca(-1));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(7));
        assertEquals(Disco.ROSSO, p.getTurno(), "la partita non cambia: tocca ancora a ROSSO");
        assertEquals(griglia(new Forza4()), griglia(p), "la partita non cambia: la griglia è ancora vuota");
    }

    @Test
    void laColonnaPiena() {
        Forza4 p = gioca(0, 0, 0, 0, 0, 0);    // rosso e giallo alternati: nessuno fa quattro in fila
        assertFalse(p.isValida(0), "la colonna 0 è piena");
        assertTrue(p.isValida(1));
        assertFalse(p.isFinita(), "una colonna piena non finisce la partita");
        String prima = griglia(p);
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0));
        assertEquals(prima, griglia(p), "la partita non cambia");
        assertEquals(Disco.ROSSO, p.getTurno(), "la partita non cambia: tocca ancora a ROSSO");
    }

    @Test
    void leMosseNonValideNonContano() {
        // tre mosse non valide, poi la partita pari: deve finire alla 42esima mossa, non prima
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.gioca(-1));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(7));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(9));
        for (int i = 0; i < 41; i++) {
            assertTrue(p.isValida(PARI[i]), "la mossa " + (i + 1) + " deve essere valida");
            p.gioca(PARI[i]);
        }
        assertFalse(p.isFinita(), "dopo 41 mosse valide c'è ancora una casella vuota: la partita non è finita");
        p.gioca(PARI[41]);
        assertTrue(p.isFinita());
        assertNull(p.getVincitore());
    }

    // ---------------------------------------------------------------- chi vince

    @Test
    void treInFilaNonBastano() {
        Forza4 p = gioca(0, 0, 1, 1, 2, 2);    // tre rossi in basso, tre gialli sopra
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    @Test
    void vinceInVerticale() {
        Forza4 p = gioca(0, 1, 0, 1, 0, 1, 0);
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    @Test
    void vinceInOrizzontale() {
        Forza4 p = gioca(0, 0, 1, 1, 2, 2, 3);
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    @Test
    void vinceInDiagonaleSalendo() {
        // ROSSO in (0,0), (1,1), (2,2), (3,3); l'ultimo disco è quello in cima alla diagonale
        Forza4 p = gioca(0, 1, 1, 2, 2, 3, 2, 3, 3, 6, 3);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleScendendo() {
        // ROSSO in (3,0), (2,1), (1,2), (0,3); l'ultimo disco è quello in cima alla diagonale
        Forza4 p = gioca(3, 2, 2, 1, 1, 0, 1, 0, 0, 6, 0);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleConIlDiscoDiMezzo() {
        // ROSSO in (0,0), (1,1), (2,2), (3,3); l'ultimo disco è il secondo dal basso, (1,1)
        Forza4 p = gioca(0, 1, 2, 2, 2, 3, 3, 3, 3, 0, 1);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleConIlDiscoInBasso() {
        // ROSSO in (0,0), (1,1), (2,2), (3,3); l'ultimo disco è quello in basso, (0,0)
        Forza4 p = gioca(1, 2, 1, 2, 2, 3, 3, 4, 6, 3, 3, 3, 0);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleScendendoConIlDiscoInBasso() {
        // ROSSO in (3,0), (2,1), (1,2), (0,3); l'ultimo disco è quello in basso, (0,3)
        Forza4 p = gioca(1, 1, 1, 0, 2, 0, 2, 5, 1, 0, 0, 0, 6, 2, 0, 6, 5, 5, 6, 2, 3);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleScendendoConIlDiscoDiMezzo() {
        // ROSSO in (3,0), (2,1), (1,2), (0,3); l'ultimo disco è il secondo dall'alto, (2,1)
        Forza4 p = gioca(1, 6, 3, 2, 2, 6, 6, 0, 2, 3, 1, 0, 0, 3, 0, 2, 6, 3, 1);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void vinceInDiagonaleFinoAllaRigaInAlto() {
        // ROSSO in (2,0), (3,1), (4,2), (5,3): la diagonale arriva alla riga 5; l'ultimo disco è quello in basso, (2,0)
        Forza4 p = gioca(5, 3, 1, 4, 6, 1, 2, 1, 3, 5, 1, 3, 3, 3, 3, 4, 4, 2, 0, 2, 2, 1, 2, 0, 6, 4, 0);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void cinqueInDiagonale() {
        // ROSSO in (0,0), (1,1), (3,3), (4,4); poi (2,2) fa cinque in diagonale
        Forza4 p = gioca(5, 3, 0, 2, 1, 4, 1, 4, 3, 3, 4, 4, 4, 2, 3, 5, 2);
        assertEquals(Disco.ROSSO, p.getVincitore(), "cinque in diagonale: vince");
    }

    @Test
    void vinceInOrizzontaleSopraLaRigaInBasso() {
        // GIALLO in (1,0), (1,1), (1,2), (1,3): la fila è nella riga 1
        Forza4 p = gioca(0, 1, 2, 3, 4, 0, 4, 1, 5, 2, 6, 3);
        assertEquals(Disco.GIALLO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    @Test
    void vinceGiallo() {
        Forza4 p = gioca(0, 1, 0, 1, 2, 1, 6, 1);
        assertEquals(Disco.GIALLO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    @Test
    void vinceNellaColonnaDiDestra() {
        // ROSSO nella colonna 6, dal terzo disco al sesto: le caselle ai bordi (in alto, a destra) contano
        Forza4 p = gioca(0, 6, 1, 6, 6, 0, 6, 1, 6, 0, 6);
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void cinqueInFila() {
        // ROSSO in basso nelle colonne 0, 1, 3, 4; poi la 2 fa cinque in fila
        Forza4 p = gioca(0, 0, 1, 1, 3, 3, 4, 4, 2);
        assertEquals(Disco.ROSSO, p.getVincitore(), "cinque in fila: vince");
    }

    // ---------------------------------------------------------------- a partita finita

    @Test
    void dopoLaVittoriaNonSiGioca() {
        Forza4 p = gioca(0, 1, 0, 1, 0, 1, 0);
        assertNull(p.getTurno(), "a partita finita non deve giocare nessuno");
        for (int c = 0; c < COLONNE; c++) {
            assertFalse(p.isValida(c), "a partita finita nessuna colonna è valida (colonna " + c + ")");
        }
        String prima = griglia(p);
        assertThrows(IllegalArgumentException.class, () -> p.gioca(2));
        assertEquals(prima, griglia(p), "la partita non cambia");
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    @Test
    void pari() {
        Forza4 p = gioca(PARI);
        assertTrue(p.isFinita());
        assertNull(p.getVincitore(), "griglia piena, nessuno ha fatto quattro in fila: pari");
        assertNull(p.getTurno());
        for (int c = 0; c < COLONNE; c++) {
            assertFalse(p.isValida(c));
        }
    }

    @Test
    void lUltimaMossaRiempieEVince() {
        Forza4 p = gioca(ULTIMA_VINCE);
        assertTrue(p.isFinita());
        assertEquals(Disco.GIALLO, p.getVincitore(), "l'ultima mossa riempie la griglia e fa quattro in fila: vince, non è pari");
    }

    @Test
    void finoAllUltimaMossaNonEFinita() {
        Forza4 p = gioca(Arrays.copyOf(PARI, 41));
        assertFalse(p.isFinita(), "con una casella vuota e nessun vincitore la partita non è finita");
        assertEquals(Disco.GIALLO, p.getTurno());
        assertTrue(p.isValida(PARI[41]));
    }

    // ---------------------------------------------------------------- ogni partita per conto suo

    @Test
    void duePartiteInsieme() {
        Forza4 a = new Forza4();
        Forza4 b = new Forza4();
        int riga = a.gioca(3);
        for (int r = 0; r < RIGHE; r++) {
            for (int c = 0; c < COLONNE; c++) {
                assertNull(b.get(r, c), "una mossa in una partita non cambia l'altra");
            }
        }
        assertEquals(Disco.ROSSO, b.getTurno());
        assertEquals(riga, b.gioca(3), "il primo disco di b cade dove è caduto il primo di a");
    }

    @Test
    void unaPartitaNuovaNonCambiaQuellaVinta() {
        Forza4 a = gioca(0, 1, 0, 1, 0, 1, 0);         // vince ROSSO
        Forza4 b = new Forza4();
        assertEquals(Disco.ROSSO, a.getVincitore(), "una partita nuova non cambia una partita già vinta");
        assertTrue(a.isFinita());
        assertNull(b.getVincitore());
        assertFalse(b.isFinita());
    }

    @Test
    void duePartiteATurno() {
        // due partite pari giocate a turno, una mossa ciascuna: devono finire tutte e due alla 42esima
        Forza4 a = new Forza4();
        Forza4 b = new Forza4();
        for (int i = 0; i < 41; i++) {
            a.gioca(PARI[i]);
            b.gioca(PARI[i]);
        }
        assertFalse(a.isFinita(), "ogni partita conta le sue mosse");
        assertFalse(b.isFinita(), "ogni partita conta le sue mosse");
        a.gioca(PARI[41]);
        b.gioca(PARI[41]);
        assertTrue(a.isFinita());
        assertTrue(b.isFinita());
    }
}
