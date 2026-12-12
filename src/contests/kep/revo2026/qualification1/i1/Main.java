package contests.kep.revo2026.qualification1.i1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int m = in.nextInt();

            long k = gcd(a, b);

            long a1 = a / k;
            long b1 = b / k;

            if (a1 == b1) {
                System.out.println(-1);
                continue;
            }

            if (gcd(a, m) != gcd(b, m)) {
                System.out.println(m);
                continue;
            }

            int j = 2;
            long d;
            long min = Integer.MAX_VALUE;

            while (j <= Math.max(a1, b1)) {
                if (a1 % j == 0 || b1 % j == 0) {
                    d = d(a, b, j);
                    if (gcd(a, d) != gcd(b, d) && min > d && d % m == 0) {
                        min = d;
                    }
                }
                j++;
            }
            System.out.println(min);
        }
    }

    private static long d(int a, int b, int j) {
        return (long) Math.pow(j, Math.min(dCount(a, j), dCount(b, j)) + 1);
    }

    private static int dCount(int a, int j) {
        int count = 0;
        while (a % j == 0) {
            count++;
            a /= j;
        }
        return count;
    }

    private static long gcd(long a, long b) {
        long temp;
        if (a < b) {
            temp = a;
            a = b;
            b = temp;
        }

        while (b != 0) {
            temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
