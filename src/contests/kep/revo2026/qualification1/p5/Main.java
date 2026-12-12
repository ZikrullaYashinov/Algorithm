package contests.kep.revo2026.qualification1.p5;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        int n = in.nextInt();

        int a2 = 0;
        int b1 = 0;
        int b2 = 0;

        for (int i = 0; i < n; i++) {
            String s = in.next();
            if (s.equals("A2")) {
                a2++;
            } else if (s.equals("B1")) {
                b1++;
            } else {
                b2++;
            }
        }

        System.out.println((b2 / 2) + (a2 / 2) + b1 / 2);

    }
}
