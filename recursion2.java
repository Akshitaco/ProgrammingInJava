//recursion stack hright logn

public class recursion2 {

    public static double calpower(int x, int n) {
        if (x == 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }
        //n is even
        if (n % 2 == 0) {
            return Math.pow(x, n / 2) * Math.pow(x, n / 2);
        } //n  is odd
        else {
            return Math.pow(x, n / 2) * Math.pow(x, n / 2) * x;
        }
    }

    //tower of henoi-
    //only one disk transferred in one step
    //smaller disks are always kept on the top of larger disk
    public static void towerOfHenoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("Transfer disk " + n + " form " + src + " to " + dest);
            return;
        }
        towerOfHenoi(n - 1, src, dest, helper);
        System.out.println("Transfer disk " + n + " form " + src + " to " + dest);
        towerOfHenoi(n - 1, helper, src, dest);

    }

    public static void printReverse(int idx, String str) {
        if (idx == 0) {
            System.out.print(str.charAt(idx));
            return;
        }
        System.out.print(str.charAt(idx));
        printReverse(idx - 1, str);
    }

    public static void main(String[] args) {
        System.out.println(calpower(3, 2));
        towerOfHenoi(5, "S", "H", "D");
        String str = "abcde";
        printReverse(str.length() - 1, str);

    }
}
