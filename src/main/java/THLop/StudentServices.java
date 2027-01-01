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

    public void displayInfoStudent(Student student) {
        System.out.println("ID: " + student.getID());
        System.out.println("Ten: " + student.getName());
        System.out.println("Tuoi: " + student.getAge());
    }

    public void displayInfoStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("ID: " + student.getID());
            System.out.println("Ten: " + student.getName());
            System.out.println("Tuoi: " + student.getAge());
        }
    }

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
}
