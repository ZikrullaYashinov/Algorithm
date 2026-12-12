package contests.kep.revo2026.qualification2.e1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k1 = in.nextInt();
        int k2 = in.nextInt();

        Map<String, Boolean> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(in.next(), false);
        }

        int m1 = in.nextInt();

        for (int i = 0; i < m1; i++) {
            String name = in.next();
            if (map.containsKey(name) && !map.get(name) && k1-- > 0) {
                map.put(name, true);
                System.out.println(name);
            }
        }

        int m2 = in.nextInt();

        for (int i = 0; i < m2; i++) {
            String name = in.next();
            if (map.containsKey(name) && !map.get(name) && k2-- > 0) {
                map.put(name, true);
                System.out.println(name);
            }
        }
    }
}