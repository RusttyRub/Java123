public class Student {
    String name;
    int age;
    int grade;
    public Student(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade =grade;
    }
        public void read () {
        }
        public void displayInfo() {
        }


public static void main(String[] args) {
   Student Student1= new Student("Ashmi",15,10);
   Student Student2 = new Student("Shivy",17,12);
    Student1.read();
    Student2.read();
        Student1.displayInfo();
        Student1.displayInfo();
    System.out.println(Student1.grade);
    System.out.println(Student2.grade);
}
}

