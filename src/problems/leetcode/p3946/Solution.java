package problems.leetcode.p3946;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int[][] dp = new int[budget + 1][items.length + 1];

        int[] bonuses = new int[items.length];
        for (int i = 0; i < items.length; i++) {
            for (int j = 0; j < items.length; j++) {
                if (i != j && items[j][0] % items[i][0] == 0) {
                    bonuses[i]++;
                }
            }
        }

        for (int i = 1; i <= budget; i++) {
            for (int j = 1; j <= items.length; j++) {
                int cost = items[j - 1][1];
                if (i < cost) {
                    dp[i][j] = dp[i][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j - 1], Math.max(dp[i - cost][j - 1] + 1 + bonuses[j - 1], dp[i - cost][j] + 1));
                }
            }
        }
        return dp[budget][items.length];
    }

    public static void main(String[] args) {
        System.out.println(new Solution().maximumSaleItems(new int[][]{{9, 16}, {20, 11}, {68, 4}, {6, 19}, {60, 5}, {39, 24}, {99, 22}, {1, 5}, {45, 24}, {24, 19}}, 28));
        System.out.println(new Solution().maximumSaleItems(new int[][]{{6, 2}, {2, 6}, {3, 4}}, 9));
    }
}