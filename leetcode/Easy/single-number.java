// Problem: Single Number
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/single-number/
// Solved on: 2026-12-29T15:55:59.237Z

class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for(int i : nums){
            res = res ^ i;
        }

        return res;
    }
}