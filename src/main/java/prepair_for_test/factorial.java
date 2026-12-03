package prepair_for_test;

public class factorial {
    public int n;
    public int result = 1;

    public static int calculateFactorial(int n) {
        if (n < 0) {
            return -1; // Return -1 for negative numbers
        }
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
