// Problem: Minimum Size Subarray Sum
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/minimum-size-subarray-sum/
// Solved on: 2026-12-27T07:06:00.093Z

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minWindow = Integer.MAX_VALUE;
        int currentSum = 0;

        // Start two pointer sliding window
        int low = 0, high = 0;
        while(high < nums.length){

            // Find current sum and increase window size
            currentSum += nums[high];
            high++;

            // Try to reduce the window size
            while(currentSum >= target){
                int currentWindowSize = high - low;

                minWindow = Math.min(minWindow, currentWindowSize);
                currentSum -= nums[low];
                low++;
            }
        }
        return minWindow == Integer.MAX_VALUE ? 0 : minWindow;
    }
}