import java.util.Scanner;
public class Circle {
    double radius;
    double area;

       public Circle(){
       }

      public void read() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius of circle:");
        this.radius = input.nextDouble();
        area = Math.PI * radius * radius;
         }

        public void isLargerThan(Circle other) {
           if(this.area> other.area) {
               System.out.println("First circle is larger:");
           } else{
                   System.out.println("Second circle is larger:");
               }
           }

         public void displayInfo(){
             System.out.println("radius = " + radius);
             System.out.println("area = " + area);
         }

        public static void main(String[] args) {
           Circle circle1= new Circle();
           Circle circle2 = new Circle();
           circle1.read();
           circle1.displayInfo();
           circle2.read();
           circle2.displayInfo();
           circle1.isLargerThan(circle2);

    }

}
