 public class factorial{  
    public static void fact(int i, int n, int fac) {
        if (n == i) {
            fac *= i;
            System.out.println(fac);
            return;
        }
        fac *= i;
        fact(i + 1, n, fac);
    }
    
    public static void main(String[] args) {
        fact(1, 5, 1);
    }
 }