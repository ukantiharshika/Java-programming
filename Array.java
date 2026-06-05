import java.util.*;
class Array
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        int size= sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++)
        {
          arr[i]=sc.nextInt();
        }
        System.out.println("Elements arr");
        for(int i=0;i<size;i++)
        {
            System.out.println(arr[i]);
        }
    }
}