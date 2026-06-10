interface Animal
{
    int legs=4;
    public void eat();
    public void sound();
}
class Cat implements Anima
{
    public void eat()
    {
        System.out.println("cat eats fish..");
    }
    public void sound()
    {
        System.out.println("Meoow");
    }
}
class Lion implements Animal{
    public void eat()
    {
        System.out.println("Lion eats Flesh");
    }
    public void sound(){
        System.out.println("Roar");
    }
    public void heLegs()
    {
        
    }
}