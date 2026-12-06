// Problem: Power of Two
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/power-of-two/
// Solved on: 2026-12-06T13:50:20.809Z

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0){
            return false;
        }
        if((n & (n - 1)) == 0){
            return true;
        }
        else {
            return false;
        }

    }
}