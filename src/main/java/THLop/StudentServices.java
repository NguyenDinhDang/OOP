package THLop;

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
    }

    public void displayInfoStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("ID: " + student.getID());
            System.out.println("Ten: " + student.getName());
            System.out.println("Tuoi: " + student.getAge());
        }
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


}
