class stringmethod
{
    public static void main(String args[])
    {
        String s="hello";
        System.out.println(s.toUpperCase());
         System.out.println(s.toLowerCase());
        char[] characters=sc.tocharArray();
        for(char ch:characters)
        {
            System.out.println(ch+" ");
        }
        // char c={'a','p','p','l','e'};
        String s2="hello";
        string s1="hello";
        System.out.println(s2==s1);
        System.out.println(s2.equals(s1));


        string s3=new String("hello");
        String s4=new String("hello");
        System.out.println(s3==s4);
        System.out.println(s3.equals(s4));

        string s5="bits";
        s5+="college";
        String s6="nspt";
        System.out.println(s5+s6);

        char c={'a','p','p','l','e'};
        System.out.println(String.valueOf(c));

        System.out.println(s6.substring(0,2));
        String s7="a123";
        System.out.println(s.isEmpty());

        string s8="mango";
        System.out.println(s8.contains("man"));
        System.out.println(s8.indexOf("n"));
        System.out.println(s8.startswith("man"));
        System.out.println(s8.endswith("go"));
    }
}