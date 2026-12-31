// Problem: Longest Mountain in Array
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/longest-mountain-in-array/
// Solved on: 2026-12-31T10:30:32.585Z

class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int maxLength = 0;
        int i = 1;

        while(i < n - 1){
            int up = 0;
            int down = 0;

            // step - 1 : check uphill
            while(i < n && arr[i] > arr[i - 1]){
                up++;
                i++;
            }

            // step 2 check downhill
            while(i < n && arr[i] < arr[i - 1]){
                down++;
                i++;
            }

            if(up > 0 && down > 0){
                maxLength = Math.max(maxLength, up + down + 1);
            }

            if(i < n && arr[i] == arr[i - 1]){
                i++;
            }
        }
        return maxLength;
    }
}