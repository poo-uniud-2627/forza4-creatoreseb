// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.Normalizer;
import org.junit.jupiter.api.Test;

/**
 * Controlla la parte della consegna che non è il codice di Forza4: in test/forza4/MieiTest.java
 * almeno cinque test (@Test), ognuno con sopra un commento «// Perché: …».
 * Non controlla cosa c'è scritto: controlla solo che ci sia.
 * Va lanciato dalla cartella del repository (è così in VS Code e su GitHub).
 */
class ConsegnaTest {

    private static final int ALMENO_TEST = 5;

    /** La cartella del repository: quella che contiene test/forza4/MieiTest.java (cercata a partire da quella corrente). */
    private static Path repository() {
        Path p = Paths.get("").toAbsolutePath();
        while (p != null) {
            if (Files.exists(p.resolve("test/forza4/MieiTest.java"))) {
                return p;
            }
            p = p.getParent();
        }
        fail("Non trovo test/forza4/MieiTest.java: lanciate i test dalla cartella del repository.");
        return null;
    }

    /** Il testo senza accenti e in minuscolo: «Perchè», «Perché» e «PERCHE» diventano «perche». */
    private static String semplice(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }

    /** Vero se la riga è un commento che comincia con «Perché:» (anche «Perchè:» o «Perche:», maiuscole o no). */
    private static boolean rigaPerche(String riga) {
        String r = riga.strip();
        return r.startsWith("//") && semplice(r.substring(2).strip()).startsWith("perche:");
    }

    @Test
    void almenoCinqueTestConIlPerche() throws IOException {
        int test = 0;
        for (Method m : MieiTest.class.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Test.class)) {
                test++;
            }
        }
        String testo = Files.readString(repository().resolve("test/forza4/MieiTest.java"), StandardCharsets.UTF_8);
        int perche = 0;
        for (String riga : testo.split("\n")) {
            if (rigaPerche(riga)) {
                perche++;
            }
        }
        assertTrue(test >= ALMENO_TEST, "In MieiTest servono almeno " + ALMENO_TEST
                + " test vostri (con @Test): ne ho trovati " + test + ".");
        assertTrue(perche >= ALMENO_TEST, "In MieiTest servono almeno " + ALMENO_TEST
                + " righe «// Perché: …», una sopra ogni test, su una riga da sola: ne ho trovate " + perche + ".");
    }
}
