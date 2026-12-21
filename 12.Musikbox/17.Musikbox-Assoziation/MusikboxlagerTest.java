import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MusikboxlagerTest
{
    private Musikboxlager lager;

    @BeforeEach
    public void setUp()
    {
        lager = new Musikboxlager("Testlager");
    }

    //anzahl Musikbox
    @Test
    public void testAnzMusikbox()
    {
        assertEquals(0, lager.anzMusikbox());
        lager.hinzufugen(new Musikbox("JBL", 50, true));
        assertEquals(1, lager.anzMusikbox());
        lager.hinzufugen(new Musikbox("Sony", 60, false));
        assertEquals(2, lager.anzMusikbox());
        lager.hinzufugen(new Musikbox("Bose", 70, true));
        assertEquals(3, lager.anzMusikbox());
        lager.hinzufugen(new Musikbox("Razer", 80, false));
        assertEquals(3, lager.anzMusikbox());
    }

    // anzahl Bluetooth
    @Test
    public void testAnzBluetooth()
    {
        assertEquals(0, lager.anzBluetooth());               
    }

    @Test
    public void testAnzBluetoothNull()
    {
        lager.hinzufugen(new Musikbox("A", 10, false));
        lager.hinzufugen(new Musikbox("B", 20, false));
        lager.hinzufugen(new Musikbox("C", 30, false));
        assertEquals(0, lager.anzBluetooth());
    }

    @Test
    public void testAnzBluetoothEins()
    {
        lager.hinzufugen(new Musikbox("A", 10, false));
        lager.hinzufugen(new Musikbox("B", 20, true));
        lager.hinzufugen(new Musikbox("C", 30, false));
        assertEquals(1, lager.anzBluetooth());
    }

    @Test
    public void testAnzBluetoothZwei()
    {
        lager.hinzufugen(new Musikbox("A", 10, true));
        lager.hinzufugen(new Musikbox("B", 20, false));
        lager.hinzufugen(new Musikbox("C", 30, true));
        assertEquals(2, lager.anzBluetooth());
    }

    @Test
    public void testAnzBluetoothDrei()
    {
        lager.hinzufugen(new Musikbox("A", 10, true));
        lager.hinzufugen(new Musikbox("B", 20, true));
        lager.hinzufugen(new Musikbox("C", 30, true));
        assertEquals(3, lager.anzBluetooth());
    }

    // min Lautstarke
    @Test
    public void testMinLeer()
    {
        assertEquals(999999, lager.minLautstaerke());
    }

    @Test
    public void testMinErsterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 10, true));
        lager.hinzufugen(new Musikbox("B", 50, false));
        lager.hinzufugen(new Musikbox("C", 80, true));
        assertEquals(10, lager.minLautstaerke());
    }

    @Test
    public void testMinZweiterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 50, true));
        lager.hinzufugen(new Musikbox("B", 10, false));
        lager.hinzufugen(new Musikbox("C", 80, true));
        assertEquals(10, lager.minLautstaerke());
    }

    @Test
    public void testMinDritterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 80, true));
        lager.hinzufugen(new Musikbox("B", 50, false));
        lager.hinzufugen(new Musikbox("C", 10, true));
        assertEquals(10, lager.minLautstaerke());
    }

    //max Lautstarke
    @Test
    public void testMaxLeer()
    {
        assertEquals(-9999, lager.maxLautstaerke());
    }

    @Test
    public void testMaxErsterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 90, true));
        lager.hinzufugen(new Musikbox("B", 50, false));
        lager.hinzufugen(new Musikbox("C", 20, true));
        assertEquals(90, lager.maxLautstaerke());
    }

    @Test
    public void testMaxZweiterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 50, true));
        lager.hinzufugen(new Musikbox("B", 90, false));
        lager.hinzufugen(new Musikbox("C", 20, true));
        assertEquals(90, lager.maxLautstaerke());
    }

    @Test
    public void testMaxDritterPlatz()
    {
        lager.hinzufugen(new Musikbox("A", 20, true));
        lager.hinzufugen(new Musikbox("B", 50, false));
        lager.hinzufugen(new Musikbox("C", 90, true));
        assertEquals(90, lager.maxLautstaerke());
    }

    // max Lautstarke ohne Bluetooth
    @Test
    public void testMaxOhneBluetoothLeer()
    {
        assertEquals(-9999, lager.maxLautstaerkeOhneBluetooth());
    }

    @Test
    public void testMaxOhneBluetoothNurBluetooth()
    {
        lager.hinzufugen(new Musikbox("A", 30, true));
        lager.hinzufugen(new Musikbox("B", 50, true));
        lager.hinzufugen(new Musikbox("C", 90, true));
        assertEquals(-9999, lager.maxLautstaerkeOhneBluetooth());
    }

    @Test
    public void testMaxOhneBluetoothGemischt()
    {
        lager.hinzufugen(new Musikbox("A", 40, false));
        lager.hinzufugen(new Musikbox("B", 65, true));
        lager.hinzufugen(new Musikbox("C", 60, true));
        assertEquals(40, lager.maxLautstaerkeOhneBluetooth());
    }
}