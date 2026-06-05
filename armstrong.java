class armstrong
{
    public static void main(String args[])
    {
        int n=153;
        int temp=n;
        int temp1=n;
        int count=0,rem=0;
        while(n>0)
        {
            rem=n%10;
            count++;
            n=n/10;
        
        }
        int sum=0,base; 
        while(temp>0){
            base=temp%10;
            sum+=math.pow(base,count);
            temp=temp/10;
            sum+=math.pow(base,count);
            temp=temp/10;
        }
        if(sum==temp){
            System.out.println("Aremstrong");

        }
        else{
            System.out.println("Not Armstrong")
        }
    }
}