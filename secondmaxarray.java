import java.util.*;
class secondmaxarray
{
    public static void main(String args[])
    {
        int [] arr={12,15,67,80,75};
        int fmax=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int ele : arr) 
        {
            if(ele>fmax)
            {
                fmax=ele;
                smax=fmax;
            }
            else if(ele > smax && ele!=fmax)
            {
                smax=ele;
            
            }
        }
        if(smax!=fmax){}
         System.out.println(smax);
    }
}