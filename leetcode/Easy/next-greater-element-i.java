// Problem: Next Greater Element I
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/next-greater-element-i/
// Solved on: 2027-01-01T10:54:34.326Z

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        // Store next greater elements
        HashMap<Integer, Integer> map = new HashMap<>();

        // Monotonic decreasing stack
        Stack<Integer> stack = new Stack<>();

        // Process nums2
        for (int num : nums2) {

            // Current number is greater than stack top
            while (!stack.isEmpty() && num > stack.peek()) {

                int smaller = stack.pop();

                // Store its next greater element
                map.put(smaller, num);
            }

            // Push current element
            stack.push(num);
        }

        // Elements without next greater element
        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }

        // Build answer for nums1
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}
