// Problem: Find Peak Element
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/find-peak-element/
// Solved on: 2027-01-01T09:20:24.388Z

class Solution {
    public int findPeakElement(int[] nums) {
        if(nums.length == 1) return 0;
        int n = nums.length;
        if(nums[0] > nums[1]) return 0;
        if(nums[n-1] > nums[n-2]) return n-1;
        int st = 1, end = n - 2;
        while(st <= end){
            int mid = st + (end - st) / 2;
            if(nums[mid - 1] < nums[mid] && nums[mid] > nums[mid + 1])
                return mid;
            else if(nums[mid] < nums[mid-1])
                end = mid - 1;
            else if(nums[mid] < nums[mid+1])
                st = mid + 1;
        }
        return -1;
    }
}