// create a method and return the sum of even numbers and pass the paramert as nums array


import java.util.*;
class SumEven
 {
    public static int evenArraySum(int nums[])
    {
        int sum=0;
        for(int ele:nums){
            if(ele%2==0){
                sum+=ele;
            }
            }
        return sum;
    }
    public static void main(String args[])
    {
    SumEven me = new SumEven();
    int[] nums={4,9,12,35,22,14};
    System.out.println("The sum is "+evenArraySum(nums));
}
}