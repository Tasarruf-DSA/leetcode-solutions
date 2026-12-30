// Problem: Single Element in a Sorted Array
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/single-element-in-a-sorted-array/
// Solved on: 2026-12-30T17:14:58.159Z

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0, right = nums.length - 1;

        while(left < right) {
            int mid = left + (right - left) / 2;

            // Ensure mid is always an even index
            if(mid % 2 == 1) mid--;

            // If the pair is valid, the single element is on the right half
            if(nums[mid] == nums[mid + 1])
                left = mid + 2;
            else
                right = mid;

        }
        return nums[left];
    }
}