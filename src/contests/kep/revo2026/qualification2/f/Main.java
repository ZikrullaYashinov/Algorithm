package contests.kep.revo2026.qualification2.f;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int d = in.nextInt();


        int sum = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {
            int a = in.nextInt();

            sum += a;

            if (a > max) {
                max = a;
            }
        }

        int x2 = 2 * sum / d;
        int x = sum / d;

        if (max < x2) {

        }


        System.out.println(n);
    }
}
