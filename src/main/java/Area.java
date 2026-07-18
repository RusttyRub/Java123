import java.util.Scanner;
public class Area {
    double radius;
    int length;
    int breadth;
    int sides;
    public Area(){
    }
        public void read(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of a circle:");
        this.radius = input.nextInt();
        System.out.print("Enter the length of a rectangle:");
        this.length= input.nextInt();
        System.out.print("Enter the breadth of a rectangle:");
        this.breadth = input.nextInt();
        System.out.print("Enter the length of the square:");
        this.sides = input.nextInt();

    }
        public void displayInfo(){
        double CircleArea = Math.PI*radius*radius;
        System.out.println(CircleArea);
        int RectangleArea = length * breadth;
        System.out.println(RectangleArea);
        int squareArea= sides *sides;
        System.out.println(squareArea);
    }

        public static void main(String[] args) {
            Area a1,a2;
            a1 = new Area();
            a2 = new Area();
            a1.read();
            a1.displayInfo();
            a2.read();
            a2.displayInfo();
        }
}
