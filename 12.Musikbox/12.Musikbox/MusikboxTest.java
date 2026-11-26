

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Die Test-Klasse MusikboxTest.
 *
 * @author  (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class MusikboxTest
{
    @Test
    public void testGetLand()
    {
        Musikbox m = new Musikbox("USA JBL", 50, true);
        assertEquals("USA", m.getLand());
        Musikbox l = new Musikbox("Deutschland Teufel", 50, true);
        assertEquals("Deutschland", l.getLand());
        assertEquals("Teufel", l.getHersteller());
    }

    @Test
    public void testGetHersteller()
    {
        Musikbox m = new Musikbox("USA JBL", 50, true);
        assertEquals("JBL", m.getHersteller());
        Musikbox j = new Musikbox("Japan Sony", 80, false);
        assertEquals("Sony", j.getHersteller());
    }

    @Test
    public void testFehlerfallKeinLeerzeichen()
    {
        Musikbox m = new Musikbox("JBL", 50, true);
        assertEquals("", m.getLand());
        assertEquals("", m.getHersteller());
    }
}