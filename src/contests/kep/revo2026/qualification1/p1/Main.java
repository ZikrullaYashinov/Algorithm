package contests.kep.revo2026.qualification1.p1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int b = in.nextInt();
        int w = in.nextInt();

        if (w <= b)
            System.out.println(0);
        else
            System.out.println(w - b);
    }
}
