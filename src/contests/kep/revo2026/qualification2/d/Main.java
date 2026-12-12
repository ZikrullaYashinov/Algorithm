package contests.kep.revo2026.qualification2.d;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        Map<String, Boolean> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String name = in.next();
            map.put(name, true);
        }

        int m = in.nextInt();

        for (int i = 0; i < m; i++) {
            String name = in.next();
            map.remove(name);
        }

        for (String name : map.keySet()) {
            System.out.println(name);
        }
    }
}