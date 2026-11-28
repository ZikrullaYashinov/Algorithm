package problems.leetcode.p3041;

class Solution {

    public static void main(String[] args) {
        System.out.println(new Solution().maxSelectedElements(new int[]{8, 10, 6, 12, 9, 12, 2, 3, 13, 19, 11, 18, 10, 16}));
        System.out.println(new Solution().maxSelectedElements(new int[]{1, 4, 7, 10}));
        System.out.println(new Solution().maxSelectedElements(new int[]{2, 1, 5, 1, 1}));
    }

    public int maxSelectedElements(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            if (num < min)
                min = num;
            if (num > max)
                max = num;
        }

        int[] arr = new int[max - min + 1];

        for (int num : nums) {
            arr[num - min]++;
        }

        int res = 0;

        boolean expandable = arr[0] > 1;
        boolean slip = arr[0] > 0;
        int count = arr[0] > 0 ? 1 : 0;

        for (int i = 1; i < arr.length; i++) {
            int cur = arr[i];

            if (!expandable && cur > 1)
                expandable = true;
            if (!slip && cur > 0)
                slip = true;

            if (cur == 0) {
                if (expandable) {
                    count++;
                    expandable = false;
                } else {
                    if (count > res)
                        res = count;
                    if (slip) slip = false;
                    else
                        count = 0;
                }
            } else {
                count++;
            }
        }

        if (count > res)
            res = count;

        return res;
    }
}