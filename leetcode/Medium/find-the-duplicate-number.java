// Problem: Find the Duplicate Number
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/find-the-duplicate-number/
// Solved on: 2026-12-27T15:22:59.168Z

class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do{
            slow = nums[slow]; // +1
            fast = nums[nums[fast]]; // +2
        } while(slow != fast);

        // Initialize slow to 0th index
        slow = nums[0];

        while(slow != fast){
            slow = nums[slow]; // +1
            fast = nums[fast]; // +1
        }
        return slow;
    }
}