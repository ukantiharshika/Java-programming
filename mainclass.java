abstract class Bank
{
    abstract public void loan(float perc);
    public void netBanking()
    {
        System.out.println("Yes net banking service avalible")
    }
}
class HDFC extends Bank
{
    publlic int loan(int perc)
    {
        System.out.println("HDFC gives loan on "+perc+"RBI")
    }
}
class SBI extends Bank
{
    publlic int loan(int perc)
    {
        System.out.println("SBI gives loan on "+perc+"")
    }
}
class mainclass
{
    public static void main(String args[])

}