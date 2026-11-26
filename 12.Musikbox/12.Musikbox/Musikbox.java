public class Musikbox 
{
    private String hersteller;
    private int lautstaerke;
    private boolean bluetooth;

    public Musikbox(String neuHersteller, int neuLautstaerke, boolean neuBluetooth)
    {
        setHersteller(neuHersteller);
        setLautstaerke(neuLautstaerke);
        setBluetooth(neuBluetooth);
        
    }
    public Musikbox()
    {
        setHersteller("UNKN");
        setLautstaerke(50);
        setBluetooth(true);
        
    }
    
    public void printMusikbox()
    {
        System.out.println(hersteller + " Musikbox: " + lautstaerke + " Lautstaerke - " + bluetooth);
    }

    public String getLand()
    {
        int pos;

        pos = hersteller.indexOf(" ");
        if (pos == -1)
        {
            System.out.println("Fehler: Kein Leerzeichen in hersteller");
            return "";
        }
        return hersteller.substring(0, pos);
    }
    
     public String getHersteller()
    {
        int pos;

        pos = hersteller.indexOf(" ");
        if (pos == -1)
        {
            System.out.println("Fehler: Kein Leerzeichen in hersteller");
            return "";
        }
        return hersteller.substring(pos + 1);
    }
    
    public int getLautstaerker()
    {
        return lautstaerke;
    }
    public boolean getBluetooth()
    {
        return bluetooth;
    }
    public void setHersteller(String neuHersteller)
    {
        hersteller = neuHersteller;
    }
    public void setLautstaerke(int neuLautstaerke)
    {
        lautstaerke = neuLautstaerke;
    }
    public void setBluetooth(boolean neuBluetooth)
    {
        bluetooth = neuBluetooth;
    }
}


