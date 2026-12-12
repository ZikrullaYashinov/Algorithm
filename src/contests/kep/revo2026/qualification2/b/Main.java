package contests.kep.revo2026.qualification2.b;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int s1 = in.nextInt();
        int s2 = in.nextInt();

        if (s1 >= n)
            System.out.println(1);
        else if (s2 >= n)
            System.out.println(2);
        else
            System.out.println(-1);
    }
}