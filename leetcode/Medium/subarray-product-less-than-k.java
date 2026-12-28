// Problem: Subarray Product Less Than K
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/subarray-product-less-than-k/
// Solved on: 2026-12-28T08:22:41.537Z

class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;

        int n = nums.length;
        long product = 1;
        int count = 0;

        for (int start = 0, end = 0; end < n; end++) {
            product *= nums[end];

            while (start <= end && product >= k) {
                product /= nums[start];
                start++;
            }

            count += (end - start + 1);
        }

        return count;
    }
}
