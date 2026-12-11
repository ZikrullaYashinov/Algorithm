package problems.leetcode.p3561;

import java.util.Stack;

class Solution {
    public String resultingString(String s) {
        Stack<Byte> stack = new Stack<>();
        for (byte b : s.getBytes()) {
            if (stack.isEmpty()) {
                stack.push(b);
                continue;
            }
            Byte peek = stack.peek();
            int abs = Math.abs(peek - b);
            if (abs == 1 || abs == 25) {
                stack.pop();
            } else {
                stack.push(b);
            }
        }
        StringBuilder res = new StringBuilder();
        for (byte c : stack) {
            res.append((char) c);
        }
        return res.toString();
    }
}