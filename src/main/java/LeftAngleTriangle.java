import java.util.Scanner;
public class LeftAngleTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n= input.nextInt();
        int line, space, star;
        for(line=n; line>=1; line--){
        for(space=1; space<=line-1; space++){
            System.out.print(" ");
        } for (star=n; star>=n-line+1; star--){
                System.out.print("*");
            }
            System.out.println();

        }
    }
}
