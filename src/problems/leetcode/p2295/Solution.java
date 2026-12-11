package problems.leetcode.p2295;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] opr: operations) {
            int index = map.get(opr[0]);
            map.remove(opr[0]);
            map.put(opr[1], index);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            nums[entry.getValue()] = entry.getKey();
        }
        return nums;
    }
}