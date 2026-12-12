package contests.kep.revo2026.qualification2.e2;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static class Pair implements Comparable<Pair> {
        int val;
        int pos;
        int posi;

        public Pair(int val, int pos, int posi) {
            this.val = val;
            this.pos = pos;
            this.posi = posi;
        }

        @Override
        public int compareTo(@NotNull Pair o) {
            return Integer.compare(pos, o.pos);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k = in.nextInt();

        Map<String, Pair> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(in.next(), new Pair(0, i, -1));
        }

        int m1 = in.nextInt();

        int pos = 0;
        for (int i = 0; i < m1; i++) {
            String name = in.next();
            if (map.containsKey(name)) {
                Pair pair = map.get(name);
                pair.posi = pos;
                pair.val += Math.max(k - pos++, 0);
                map.put(name, pair);
            }
        }

        int m2 = in.nextInt();

        pos = 0;
        for (int i = 0; i < m2; i++) {
            String name = in.next();
            if (map.containsKey(name)) {
                Pair pair = map.get(name);
                if (k - pair.posi - 1 > pos) {
                    pair.val -= k - pair.posi - pos - 1;
                }
                pair.val += Math.max(k - pos++, 0);
                map.put(name, pair);
            }
        }

        for (Pair pair : map.values().stream().sorted().toList()) {
            System.out.println(pair.val);
        }
    }
}