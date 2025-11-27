import java.util.*;

class ATM {

    float Balance;
    int PIN = 5674;

    public void checkpin() {

        System.out.println("WELCOME IN OUR ATM SERVICE ! ");
        System.out.println("Enter your pin: ");
        Scanner sc = new Scanner(System.in);

        int enteredpin = sc.nextInt();
        if(enteredpin == PIN){
            menu();
        }
        else{
            System.out.println("Please Enter a valid pin");
            // menu();
        }
    }


    public void menu(){
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdrawl Money");
        System.out.println("3. Deposite Money");
        System.out.println("4. EXIT");

        Scanner sc = new Scanner (System.in);
        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        }
        else if (opt == 2) {
            withdrawlMoney();
        }
        else if (opt == 3) {
            depositeMoney();
        }
        else if (opt == 4) {
            return;
        }
        else{
           System.out.println("Please Enter a valid choice "); 
        }
    }

    public void checkBalance(){
        System.out.println("Balance: "+ Balance);
        menu();
    }

    public void withdrawlMoney(){
        System.out.println("Enter your amount for withdrawl: ");
        
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        if (amount > Balance) {
            System.out.println("Insufficient Balance");
        }
        else{
            Balance = Balance - amount;
            System.out.println("Money Withdrawl Successful");
        }
        menu();
    }

    public void depositeMoney(){
        System.out.println("Enter the amount for deposite");

        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        Balance = Balance + amount;
        System.out.println("Money deposited successfully ");

        menu();
    }           
}



public class ATMmachine {
    public static void main(String[] args) {
        
        ATM obj = new ATM();
        obj.checkpin();
    }
}
