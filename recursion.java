
public class recursion {

    public static void printNum(int n) {
        if (n == 6) {
            return;
        }
        System.out.println(n);
        printNum(n + 1);
    }

    public static void printSum(int i, int sum, int n) {
        if (i == n) {
            sum += i;
            System.out.println(sum);
            return;
        }
        sum += i;
        printSum(i + 1, sum, n);
    }

    public static void fibonacci(int n, int a, int b) {
        if (n == 0) {
            return;
        }
        int c = a + b;
        System.out.println(c + " ");
        fibonacci(n - 1, b, c);
    }

    public static double stackHeigth(int n, int x) {
        if (x == 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }
        double power = Math.pow(x, n - 1);
        double xpow = x * power;
        return xpow;
    }

    public static void main(String[] args) {
        printNum(1);
        printSum(1, 0, 5);
        int n = 7, a = 0, b = 1;
        System.out.print(a + " ");
        System.out.print(b + " ");
        fibonacci(n - 2, a, b);
        stackHeigth(2, 4);
    }
}
