import java.util.Scanner;
class Age
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age");
        int age=sc. nextInt();
        System.out.println((age>=18)?"Eligible for vote":"Not Eligible for vote");
    }
}