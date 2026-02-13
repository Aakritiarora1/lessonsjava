import java.util.Scanner;

public class java {

    public static int factorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static int binarycoeff(int n, int r) {
        int fn = factorial(n);
        int fr = factorial(r);
        int fnmr = factorial(n - r);

        int binarycoeff = fn / (fr * fnmr);
        return binarycoeff;
    }

    public static void main(String args[]) {
       // System.out.println(binarycoeff(5, 2)); // Output: 10

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.print("Enter value of r: ");
        int r = sc.nextInt();

        System.out.println("Binomial Coefficient C(" + n + ", " + r + ") = " + binarycoeff(n, r));

        sc.close();
    }
}

