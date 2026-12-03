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

    
    public static int calculateFactorial(int n) {
        int result = 1;
        if (n < 0) {
            return -1; 
        }
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void printPrime(int n, int m) {
        for (int i =n; i<=m; i++) {
            if(isPrime(i)) {
                System.out.println(i);
            } 
        }
    }

    public static void hat (int n, int m) {
        int result = 1;
        for (int i = 0; i< m ; i++) {
            result *=n  ;
        }
        System.out.println("Ket qua cua " + n + " mu " + m + " la: " + result);
    }

    public static void caculateSumFactorial(int n) {
        int sum = 0;
        for (int i =0; i<n; i++) {
            sum += calculateFactorial(i);
        }
        System.out.println("Tong giai thua cua cac so tu 0 den " + (n - 1) + " la: " + sum);
    }

    public static void main (String arg[]) {
        System.out.println("Xin chào lão bản");
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();

        boolean check = isPrime(n);

        if(check) {
            System.out.println("La so nguyen to");
        } else {
            System.out.println("Khong la so nguyen to");
        }

        int giaithua = calculateFactorial(n);
        System.out.println("Giai thua cua " + n + " la: " + giaithua);
        int m = scanner.nextInt();
        printPrime(n, m);
        hat(n, m);
        caculateSumFactorial(n);
        scanner.close();    
    }
    

    
}
