// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

/** I due colori dei dischi. */
public enum Disco {
    ROSSO, GIALLO;

    /** L'altro colore: GIALLO per ROSSO, ROSSO per GIALLO. */
    public Disco altro() {
        return this == ROSSO ? GIALLO : ROSSO;
    }
}
