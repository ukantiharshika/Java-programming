class towerofhanoi{
    public static void towerofhanoi(int n,char s,char d,char a)
    {
        if(n==0)
        return;
        else{
            towerofhanoi(n-1,s,aux,d);
            System.out.println("Disk"+n+"transfer from"+s+"")
            towerofhanoi(n-1,aux,s,d);
        }
    }
    public static void main(String args[])
    {
        towerofhanoi
    }
}