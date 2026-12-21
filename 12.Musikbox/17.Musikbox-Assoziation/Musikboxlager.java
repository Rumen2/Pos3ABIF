public class Musikboxlager
{
    private String name;
    private Musikbox musikbox0;
    private Musikbox musikbox1;
    private Musikbox musikbox2;

    public Musikboxlager()
    {
        this.name = "SuperMusikboxlager";
    }

    public Musikboxlager(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void hinzufugen(Musikbox neu)
    {
        if (musikbox0 == null)
        {
            musikbox0 = neu;
        }
        else if (musikbox1 == null)
        {
            musikbox1 = neu;
        }
        else if (musikbox2 == null)
        {
            musikbox2 = neu;
        }
        else
        {
            System.out.println("Fehler: Das Lager ist voll!");
        }
    }

    public void printMusikboxlager()
    {
        System.out.println(name);
        if (musikbox0 != null)
        {
            musikbox0.printMusikbox();
        }
        if (musikbox1 != null)
        {
            musikbox1.printMusikbox();
        }
        if (musikbox2 != null)
        {
            musikbox2.printMusikbox();
        }
    }

    public int anzMusikbox()
    {
        int anz = 0;
        if (musikbox0 != null) anz++;
        if (musikbox1 != null) anz++;
        if (musikbox2 != null) anz++;
        return anz;
    }

    public int anzBluetooth()
    {
        int anz = 0;
        if (musikbox0 != null && musikbox0.getBluetooth()) anz++;
        if (musikbox1 != null && musikbox1.getBluetooth()) anz++;
        if (musikbox2 != null && musikbox2.getBluetooth()) anz++;
        return anz;
    }

    public int minLautstaerke()
    {
        int min = 999999;
        if (musikbox0 != null && musikbox0.getLautstaerker() < min)
        {
            min = musikbox0.getLautstaerker();
        }
        if (musikbox1 != null && musikbox1.getLautstaerker() < min)
        {
            min = musikbox1.getLautstaerker();
        }
        if (musikbox2 != null && musikbox2.getLautstaerker() < min)
        {
            min = musikbox2.getLautstaerker();
        }
        return min;
    }

    public int maxLautstaerke()
    {
        int max = -9999;
        if (musikbox0 != null && musikbox0.getLautstaerker() > max)
        {
            max = musikbox0.getLautstaerker();
        }
        if (musikbox1 != null && musikbox1.getLautstaerker() > max)
        {
            max = musikbox1.getLautstaerker();
        }
        if (musikbox2 != null && musikbox2.getLautstaerker() > max)
        {
            max = musikbox2.getLautstaerker();
        }
        return max;
    }

    public int maxLautstaerkeOhneBluetooth()
    {
        int max = -9999;
        if (musikbox0 != null && !musikbox0.getBluetooth() && musikbox0.getLautstaerker() > max)
        {
            max = musikbox0.getLautstaerker();
        }
        if (musikbox1 != null && !musikbox1.getBluetooth() && musikbox1.getLautstaerker() > max)
        {
            max = musikbox1.getLautstaerker();
        }
        if (musikbox2 != null && !musikbox2.getBluetooth() && musikbox2.getLautstaerker() > max)
        {
            max = musikbox2.getLautstaerker();
        }
        return max;
    }
}