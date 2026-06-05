import java.util.*;
class Araecricle
{
    public static float Area(float r)
    {
        return 3.14f*r*r;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        float r=sc.nextFloat();
        System.out.println(Area(r));
    }
}
