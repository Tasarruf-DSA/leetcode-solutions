// Problem: Missing Number
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/missing-number/
// Solved on: 2026-12-27T15:30:39.839Z

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int actualSum = 0;
        int expectedSum = n * (n + 1) / 2;

        for(int num : nums){
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}