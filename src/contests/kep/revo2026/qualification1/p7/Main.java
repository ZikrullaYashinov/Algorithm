package contests.kep.revo2026.qualification1.p7;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int m = in.nextInt();


        int[] arr1 = new int[n];
        int[] arr2 = new int[m];

        for (int i = 0; i < n; i++) {
            arr1[i] = in.nextInt();
        }
        for (int i = 0; i < m; i++) {
            arr2[i] = in.nextInt();
        }

        int min = Math.min(n, m);

        int prefix = 0;
        while (prefix < min && arr1[prefix] == arr2[prefix]) {
            prefix++;
        }

        int suffix = 0;
        while (suffix < min - prefix && arr1[n - 1 - suffix] == arr2[m - 1 - suffix]) {
            suffix++;
        }


        int a1 = 0;
        if (prefix + suffix < n) {
            a1 = n - prefix - suffix;
        }
        int a2 = 0;
        if (prefix + suffix < m) {
            a2 = m - prefix - suffix;
        }
        System.out.println(a1 + a2);

    }
}
