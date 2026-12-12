package problems.leetcode.p3411;

class Solution {

    public static void main(String[] args) {
        System.out.println(new Solution().maxLength(new int[]{1, 2, 1, 2, 1, 1, 1}));
    }

    public int maxLength(int[] nums) {
        boolean[] arr = new boolean[11];
        int max = 0;
        int count = 0;
        for (int num : nums) {
            if (valid(num, arr)) {
                arr[num] = true;
                count++;
            } else {
                arr = new boolean[11];
                max = Math.max(max, count);
                count = 0;
            }
        }
        return max;
    }

    private boolean valid(int num, boolean[] arr) {
        for (int j = 2; j < arr.length; j++)
            if (arr[j] && gcd(num, j) > 1)
                return false;
        return true;
    }

    private int lcm(int a, int b) {
        return a * b / gcd(a, b);
    }

    private int gcd(int a, int b) {
        int temp;
        if (a < b) {
            temp = a;
            a = b;
            b = temp;
        }
        while (b > 0) {
            temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}