import java.util.Scanner;
public class Rectangle {
    int width;
    int height;

    public Rectangle() {
    }
    public void read(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter width:");
        this.width= input.nextInt();
        System.out.println("Enter height:");
        this.height = input.nextInt();

    } public void displayInfo(){
       int area= width*height;
       System.out.println("area = " + area);
       int peri= 2*(width+height);
       System.out.println("peri = " + peri);

    }
    public static void main(String[] args) {
        Rectangle rectangle1, rectangle2;
        rectangle1 = new Rectangle();
        rectangle2 = new Rectangle();
        rectangle1.read();
        rectangle1.displayInfo();
        rectangle2.read();
        rectangle2.displayInfo();
    }
}
