class Method
{

public static void sayHello(String name)
{
    System.out.println("Hello" +name);
}
public static void main(String args[])
{
    Method me = new Method();
    sayHello("Harshika");
    sayHello("Vignesh");
}
}