class ATMDetails
{
    String card_type="debit";
    private static int pin=4567;
    int card_no=12345;
    int amount=100000;

    public void setPin(int newPin){
        this.pin=newPin;
        System.out.println("Pin changed successfully");
    }
    public int getPin(){
        return this.pin;
    }
}
class ATM{
    public static void main(String args[]){
        ATMDetails sbi = new ATMDetails();
        System.out.println(sbi.getPin());
        sbi.setPin(1010);
        System.out.println(sbi.getPin());
    }
}