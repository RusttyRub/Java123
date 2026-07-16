import java.util.Scanner;
public class BankAccount {
    double balance;

        public BankAccount(){
    }
        public void read(){
        Scanner input= new Scanner(System.in);
        System.out.println("Enter initial balance:");
        balance = input.nextDouble();
    }
        public void deposit(){
        Scanner input= new Scanner(System.in);
        System.out.println("Enter the deposit amount:");
        double amt = input.nextDouble();
        balance = balance+ amt;

    }
         public void withdraw() {
             Scanner input = new Scanner(System.in);
             System.out.println("Enter the withdraw amount:");
             double with = input.nextDouble();
             if (with <= balance) {
                 balance = balance - with;
             } else {
                 System.out.println("You got no money to withdraw:");
             }
         }
         public void displayBalance(){
             System.out.println("balance = " + balance);
        }

    public static void main(String[] args) {
        BankAccount bankaccount1, bankaccount2;
        bankaccount1= new BankAccount();
        bankaccount2= new BankAccount();
        bankaccount1.read();
        bankaccount1.deposit();
        bankaccount1.withdraw();
        bankaccount1.displayBalance();
        bankaccount2.read();
        bankaccount2.deposit();
        bankaccount2.withdraw();
        bankaccount2.displayBalance();
    }
}