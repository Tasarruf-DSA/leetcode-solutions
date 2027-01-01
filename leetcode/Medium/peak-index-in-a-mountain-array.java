// Problem: Peak Index in a Mountain Array
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/
// Solved on: 2027-01-01T09:17:48.363Z

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int st = 1, end = arr.length-2;

        while(st <= end){
            int mid = st + (end - st) / 2;
            if(arr[mid - 1] < arr[mid] && arr[mid] > arr[mid + 1])
                return mid;
            else if(arr[mid - 1] < arr[mid]) st = mid + 1;
            else end = mid - 1;
        }
        return -1;
    }
}