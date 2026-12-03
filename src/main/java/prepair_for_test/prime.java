package prepair_for_test;

public class prime {
    public int n;
    public boolean isPrime = true;

    public boolean isPrime (int n) {
        if (n < 1) {
            return false;
        }
        for (int i = 2; i< Math.sqrt(n) ; i++) { 
            if (n%i ==0 ) {
                isPrime = false;
            }
        }
        return isPrime;
    }
}
