import java.util.Scanner;
public class Prime {
    int i, n;
       public Prime(){
    }
       public void read(){
           Scanner input = new Scanner(System.in);
        System.out.println("Enter any number:");
        n = input.nextInt();
    }   boolean isPrime= true;
       public void isPrime(int n){
           if (n <= 1){
               System.out.println("False");
               return;
           }
         for (i=2; i<n; i++) {
             if (n % i == 0) {
                 isPrime = false;
                 break;
             }
         }
         if(isPrime) {
             System.out.println("True");
         }
             else{
                 System.out.println("False");
             }
         }
       public void displayInfo(){
        System.out.println("n = " + n);
    }
       public static void main(String[] args) {
        Prime prime1;
        prime1 = new Prime();
        prime1.read();
        prime1.displayInfo();
        prime1.isPrime(prime1.n);
    }
}
