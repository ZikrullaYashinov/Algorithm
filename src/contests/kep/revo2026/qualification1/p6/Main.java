package contests.kep.revo2026.qualification1.p6;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Map<Integer, int[]> map = new TreeMap<>();

        int n = in.nextInt();
        int d = in.nextInt();

        for (int i = 0; i < n; i++) {
            String s = in.next();
            Integer t = in.nextInt();

            int[] val = map.getOrDefault(t, new int[]{0, 0, 0});

            if (s.equals("A2")) {
                val[0]++;
            } else if (s.equals("B1")) {
                val[1]++;
            } else {
                val[2]++;
            }

            map.put(t, val);
        }

        int[] window = new int[3];

        int start = 0;
        int max = 0;
        int maxT = 0;
        int count;

        Map.Entry<Integer, int[]>[] entries = map.entrySet().toArray(Map.Entry[]::new);

        for (Map.Entry<Integer, int[]> entry : entries) {
            Integer t = entry.getKey();
            int[] val = entry.getValue();
            add(window, val);

            if (t <= d || d == 0) {
                count = count(window);
                if (max < count) {
                    max = count;
                    maxT = t;
                }

                if (d == 0) {
                    window = new int[3];
                }

            } else {
                Map.Entry<Integer, int[]> entryStart = entries[start];
                Integer tStart = entryStart.getKey();
                int[] valStart = entryStart.getValue();

                while (tStart < t - d) {
                    remove(window, valStart);

                    entryStart = entries[++start];

                    tStart = entryStart.getKey();
                    valStart = entryStart.getValue();
                }

                count = count(window);
                if (max < count) {
                    max = count;
                    maxT = t;
                }
            }

        }


        System.out.println(max + " " + maxT);
    }

    private static void remove(int[] window, int[] val) {
        for (int j = 0; j < val.length; j++) {
            window[j] -= val[j];
        }
    }

    private static void add(int[] window, int[] val) {
        for (int j = 0; j < val.length; j++) {
            window[j] += val[j];
        }
    }

    private static int count(int[] arr) {
        return arr[0] / 2 + arr[1] / 2 + arr[2] / 2;
    }
}
