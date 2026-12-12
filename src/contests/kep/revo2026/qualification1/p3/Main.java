package contests.kep.revo2026.qualification1.p3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int r = in.nextInt();

        if (r == 1)
            System.out.println(30_000_000);
        else if (r == 2) {
            System.out.println(20_000_000);
        } else if (r == 3) {
            System.out.println(10_000_000);
        } else if (r <= 10) {
            System.out.println(2_000_000);
        } else if (r <= 20) {
            System.out.println(1_000_000);
        } else {
            System.out.println(0);
        }
    }
}

