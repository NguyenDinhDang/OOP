package THLop;
import java.util.*;

public class Main {
    public static void main () {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Starting...");

        // int id = scanner.nextInt();
        // scanner.nextLine();
        // String name = scanner.nextLine();
        // int age = scanner.nextInt();

        // Student st1 = new Student();
        // st1.setName(name);
        // st1.setID(id);
        // st1.setAge(age);
        
        // Student[] students = {
        //     new Student(1, "Nguyen", 19),
        //     new Student(2, "Trang", 20),
        //     new Student(15, "Lo", 20)
        // };

        StudentServices service = new StudentServices();
        
        
        int n = 3;
        Student[] students = service.inputStudent(n);
        // int k = 10;
        // service.filterStudentByID(students, k);


        System.out.println("Danh sach sinh vien");
        for (Student student : students) {
            service.displayInfoStudent(student);
        }

        scanner.close();
        System.out.println("Done");
       
    }
}
