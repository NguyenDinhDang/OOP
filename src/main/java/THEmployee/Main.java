package THEmployee;
import java.util.*;

public class Main {

    public static void main(String[] args) {
      System.out.println("Start Program");
      Employee[] employees = {
        new Developer(1, "Nguyen", 5000000, 500000),
        new Designer(2, "Khang", 4000000, 3),
        new Manager(3, "Trang", 20000000, 50)
      };
     

      for (Employee employee : employees ) {
        employee.work;
      }

    }

}
