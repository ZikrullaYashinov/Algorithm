package contests.kep.revo2026.qualification2.e;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int sum = 0;

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int p = in.nextInt();
            sum += p;
            arr[i] = p;
        }

        int prefixSum = 0;
        int suffixSum = sum;

        int min = Integer.MAX_VALUE;
        int res = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += arr[i];
            suffixSum -= arr[i];

            if (Math.abs(prefixSum - suffixSum) < min) {
                min = Math.abs(prefixSum - suffixSum);
                res = i + 1;
            }
        }

        System.out.println(res);

    }
}