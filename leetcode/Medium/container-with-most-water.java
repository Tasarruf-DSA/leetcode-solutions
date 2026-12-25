// Problem: Container With Most Water
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/container-with-most-water/
// Solved on: 2026-12-25T09:51:37.153Z

class Solution {
    public int maxArea(int[] height) {
        int lp = 0;
        int rp = height.length - 1; 
        int ans = 0;

        while(lp < rp){
            int w = rp - lp;
            int h = Math.min(height[rp], height[lp]);
            int currentWater = w * h;
            ans = Math.max(ans, currentWater);
            if(height[lp] < height[rp]) {
                lp++;
            } else {
                rp--;
            }
        }
        return ans;
    }
}