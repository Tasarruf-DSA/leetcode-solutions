// Problem: Two Sum II - Input Array Is Sorted
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Solved on: 2026-12-26T12:50:08.225Z

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length-1;
        while(left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target) {
                return new int[]{left+1, right+1};
            }
            else if(sum < target) left++;
            else right--;
        }
        return new int[] {};
    }
}