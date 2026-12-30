package THLop;

public class displayInfoStudent {
    public void displayInfoStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("ID: " + student.getID());
            System.out.println("Ten: " + student.getName());
            System.out.println("Tuoi: " + student.getAge());
        }
    }

    public void displayInfoStd (Student student) {
        System.out.println("ID: " + student.getID());
        System.out.println("Ten: " + student.getName());
        System.out.println("Tuoi: " + student.getAge());
    }
}
