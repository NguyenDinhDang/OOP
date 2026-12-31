package THLop;

public class StudentServices {

    // Filter student by ID
    public void filterStudentByID(Student[] students, int k) {
        for (int i = 0; i < students.length ;i++) {
            if (students[i].getID() < k) {
                System.out.println("ID" + students[i].getID());
                System.out.println("Name" + students[i].getName());
                System.out.println("Age" + students[i].getAge());
            }
        }
    }
}
