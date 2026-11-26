
/**
 * Write a description of class Formel28 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Formel28
{
    public int berechne(int x, int y)
    {
        int z;

        z = x*y - 2*y*y;
        return z;
    }

    public int berechne(int a, int b, int c)
    {
        int e;

        e = berechne(a, c) + berechne(b, a) + berechne(c, 3);
        return e;
    }
}