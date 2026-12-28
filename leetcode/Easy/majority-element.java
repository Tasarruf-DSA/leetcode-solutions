// Problem: Majority Element
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/majority-element/
// Solved on: 2026-12-28T06:31:03.070Z

class Solution {
    public int majorityElement(int[] nums) {
        int ans = 0, freq = 0;
        for(int i = 0; i < nums.length; i++){
            if(freq == 0){
                ans = nums[i];
            }
            if(ans == nums[i]){
                freq++;
            } else {
                freq--;
            }
        }
        return ans;
    }
}