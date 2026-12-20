// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che inserisce il disco dall'alto invece che dal basso o che sbaglia la riga restituita da gioca viola la regola 2.
    @Test
    void dischiSiImpilanoDalBasso() {
        Forza4 p = new Forza4();
        int r0 = p.gioca(2);
        int r1 = p.gioca(2);
        assertEquals(0, r0);
        assertEquals(1, r1);
        assertEquals(Disco.ROSSO, p.get(0, 2));
        assertEquals(Disco.GIALLO, p.get(1, 2));
        assertNull(p.get(2, 2));
    }

    // Perché: un codice che lancia un'eccezione in isValida per indici fuori griglia invece di restituire false viola il contratto di isValida.
    @Test
    void isValidaNonLanciaPerColonneInesistenti() {
        Forza4 p = new Forza4();
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(Forza4.COLONNE));
        assertTrue(p.isValida(0));
    }

    // Perché: un codice che permette di giocare su una colonna piena o che cambia il turno anche dopo una mossa non valida viola il contratto di gioca.
    @Test
    void colonnaPienaLanciaENonCambiaTurno() {
        // Riempie la colonna 0 (6 dischi: R, G, R, G, R, G)
        Forza4 p = giocaTutte(new int[] {0, 0, 0, 0, 0, 0});
        assertFalse(p.isValida(0));
        Disco turnoPrima = p.getTurno();
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0));
        assertEquals(turnoPrima, p.getTurno());
    }

    // Perché: un codice che non riconosce la vittoria in verticale o che lascia il turno attivo a partita finita viola le regole 3 e il contratto di getTurno.
    @Test
    void vittoriaVerticaleChiudePartita() {
        // R: 0, G: 1, R: 0, G: 1, R: 0, G: 1, R: 0 (quattro rossi nella colonna 0)
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertTrue(p.isFinita());
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertNull(p.getTurno());
        assertFalse(p.isValida(3));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(3));
    }

    // Perché: un codice che non controlla i limiti in get restituisce null o lancia ArrayIndexOutOfBoundsException invece di IllegalArgumentException.
    @Test
    void getFuoriGrigliaLanciaIllegalArgumentException() {
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.get(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> p.get(Forza4.RIGHE, 0));
        assertThrows(IllegalArgumentException.class, () -> p.get(0, -1));
        assertThrows(IllegalArgumentException.class, () -> p.get(0, Forza4.COLONNE));
    }
}
