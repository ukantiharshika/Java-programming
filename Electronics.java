class Electronics
{
    public void turnOn(){

    }
}
 
class SmartPhone extends Electronics{
    public void takeSelfie(){
        system.out.println("Devices has trurned on....");
    }
}
class SmartPhone extends Electronics{
        public void takeSelfie(){
            system.out.println("wow its nice pic!");
        }
}
class SingleInheritanceExample
{
    public static void main(String args[])
    {
        SmartPhone iphone = new SmartPhone();
        iphone.turnOn();
        iphone.takeSelfie();
        Electronics e = new Electronics();
    }
}