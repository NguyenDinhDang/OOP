package prepair_for_test;
import java.util.Scanner;

public class Main {
    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }


    public static void main (String arg[]) {
        System.out.println("Hello World");
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();

        boolean check = isPrime(n);

        if(check) {
            System.out.println("La so nguyen to");
        } else {
            System.out.println("Khong la so nguyen to");
        }
        scanner.close();
    }
    

    
}
