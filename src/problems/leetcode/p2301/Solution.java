package problems.leetcode.p2301;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[256][256];

        for (char[] mapping : mappings) {
            map[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int k = sub.length();

        for (int i = 0; i <= n - k; i++) {
            if (check(map, s.substring(i, i + k), sub)) {
                return true;
            }
        }

        return false;
    }

    private boolean check(boolean[][] map, String target, String sub) {
        for (int i = 0; i < target.length(); i++) {
            if (sub.charAt(i) != target.charAt(i) && !map[sub.charAt(i)][target.charAt(i)]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        new Solution().matchReplacement("fool3e7bar", "leet", new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}});
    }
}