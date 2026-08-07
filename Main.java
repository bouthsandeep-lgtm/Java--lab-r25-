// Jvdroid-main: Main
import java.util.*;

class Student {
    int id;
    String name;
    double marks;
    
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class Main {
    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n1.Add 2.View 3.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if(ch == 1) {
                System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Marks: "); double m = sc.nextDouble();
                list.add(new Student(id, name, m));
                System.out.println("Student Added!");
            }
            else if(ch == 2) {
                if(list.isEmpty()) System.out.println("No students!");
                for(Student s : list) 
                    System.out.println("ID:" + s.id + " Name:" + s.name + " Marks:" + s.marks);
            }
            else if(ch == 3) {
                System.out.println("Exit");
                break;
            }
            else {
                System.out.println("Wrong choice! give only 1,2,3 choice"); 
            }
        }
    }
}