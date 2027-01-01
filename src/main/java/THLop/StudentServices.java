package THLop;
import java.util.Scanner;

public class StudentServices {

    // Filter student by ID
    public void filterStudentByID(Student[] students, int k) {
        for (int i = 0; i < students.length ;i++) {
            if (students[i].getID() < k) {
                displayInfoStudent(students[i]);
            }
        }
    }

    public void displayInfoStudent(Student student) {
        System.out.println("ID: " + student.getID());
        System.out.println("Ten: " + student.getName());
        System.out.println("Tuoi: " + student.getAge());

        System.out.println("");
    }

    /*
        Nạp chồng phương thức search
    */

    // Tìm bằng id
    public Student findStudent(Student[] students, int id) {

        for (int i = 0; i < students.length ; i++) {
            if (id <= 0 && students[i].getID() == id ) {
                return students[i];
            }
        }

        return null;
    }
    
    // Tìm bằng id và tên 
    public Student findStudent(Student[] students, int id, String name) {

        for (int i = 0; i < students.length ; i++) {
            if (id <= 0 && students[i].getID() == id ) {
                return students[i];
            }

            if (name != null && (students[i].getName()).equalsIgnoreCase(name)) {
                return students[i];
            }
        }

        return null;
    }

    // Tìm bằng id, tên và tuổi
    public Student findStudent(Student[] students, int id, String name, int age) {

        for (int i = 0; i < students.length ; i++) {
            if (id <= 0 && students[i].getID() == id ) {
                return students[i];
            }

            if (name != null && (students[i].getName()).equalsIgnoreCase(name)) {
                return students[i];
            }

            if (id <= 0 && students[i].getAge() == age ) {
                return students[i];
            }
        }

        return null;
    }

    public Student[] inputStudent(int n) {
        Scanner scanner = new Scanner(System.in);
        Student[] students = new Student[n];
        for ( int i = 0; i < n; i++) {
            System.out.println("Nhap sinh vien thu " + (i + 1));
            System.out.print("ID " + (i + 1) + ":");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Name " + (i + 1) + ":");
            String name = scanner.nextLine();
            System.out.print("Age " + (i + 1) + ":");
            int age = scanner.nextInt();

            students[i] = new Student(id, name, age);
        }

        scanner.close();
        System.out.println("Added sucess");
        return students;
    }

}
