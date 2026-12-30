package THLop;
import java.util.*;

public class Main {
    public static void main () {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Starting...");

        int id = scanner.nextInt();
        scanner.nextLine();
        String name = scanner.nextLine();
        int age = scanner.nextInt();

        Student st1 = new Student();
        st1.setName(name);
        st1.setID(id);
        st1.setAge(age);

        displayInfoStudent display = new displayInfoStudent();

        display.displayInfoStd(st1);

        scanner.close();
       
    }
}
