// Jvdroid-main: Student Management System
import java.io.*;
import java.util.*;

class Student implements Serializable { 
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
    static HashMap<Integer, Student> map = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static String FILE_NAME = "students.dat"; 

    public static void main(String[] args) {
        loadFromFile(); 
        
        while(true) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1.Add Student");
            System.out.println("2.View All");
            System.out.println("3.Search by ID");
            System.out.println("4.Delete by ID");
            System.out.println("5.Save & Exit");
            System.out.print("Enter choice: ");
            
            int ch = sc.nextInt();
            sc.nextLine(); 

            if(ch == 1) addStudent();
            else if(ch == 2) viewStudents();
            else if(ch == 3) searchStudent();
            else if(ch == 4) deleteStudent();
            else if(ch == 5) { 
                saveToFile(); 
                System.out.println("Data Saved! Bye Bye");
                break; 
            }
            else System.out.println("Wrong choice! 1 to 5 matrame");
        }
        sc.close();
    }
    
    static void addStudent() {
        System.out.print("Enter ID: "); 
        int id = sc.nextInt(); 
        sc.nextLine();
        
        if(map.containsKey(id)) {
            System.out.println("ID already exists!");
            return;
        }
        
        System.out.print("Enter Name: "); 
        String name = sc.nextLine();
        System.out.print("Enter Marks: "); 
        double m = sc.nextDouble(); 
        sc.nextLine();
        
        Student s = new Student(id, name, m);
        list.add(s);
        map.put(id, s);
        System.out.println("Student Added Successfully!");
    }
    
    static void viewStudents() {
        if(list.isEmpty()) {
            System.out.println("No students found!");
        }
        else {
            System.out.println("\n--- All Students ---");
            for(Student s : list) 
                System.out.println("ID:" + s.id + " | Name:" + s.name + " | Marks:" + s.marks);
        }
    }
    
    static void searchStudent() {
        System.out.print("Enter ID to Search: ");
        int id = sc.nextInt(); 
        sc.nextLine();
        
        if(map.containsKey(id)) {
            Student s = map.get(id);
            System.out.println("Found! ID:" + s.id + " | Name:" + s.name + " | Marks:" + s.marks);
        } else {
            System.out.println("Student not found!");
        }
    }
    
    static void deleteStudent() {
        System.out.print("Enter ID to Delete: ");
        int id = sc.nextInt(); 
        sc.nextLine();
        
        if(map.containsKey(id)) {
            Student s = map.get(id);
            list.remove(s);
            map.remove(id);
            System.out.println("Student Deleted!");
        } else {
            System.out.println("Student not found!");
        }
    }
    
    
    static void saveToFile() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            out.writeObject(list);
            out.close();
        } catch(Exception e) {
            System.out.println("Error saving: " + e);
        }
    }
    
    
    static void loadFromFile() {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME));
            list = (ArrayList<Student>) in.readObject();
            in.close();
            
            for(Student s : list) {
                map.put(s.id, s);
            }
            System.out.println("Loaded " + list.size() + " students from file");
        } catch(Exception e) {
            System.out.println("No previous data found. Starting fresh.");
        }
    }
}
