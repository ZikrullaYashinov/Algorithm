package contests.kep.revo2026.qualification2.c;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int s1 = in.nextInt();
        int p1 = in.nextInt();
        int s2 = in.nextInt();
        int p2 = in.nextInt();

        if (s1 >= n && s2 >= n) {
            if (p1 < p2)
                System.out.println(p1);
            else
                System.out.println(p2);
        } else if (s1 >= n)
            System.out.println(p1);
        else if (s2 >= n)
            System.out.println(p2);
        else
            System.out.println(-1);
    }
}