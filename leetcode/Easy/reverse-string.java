// Problem: Reverse String
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/reverse-string/
// Solved on: 2026-12-26T13:29:08.902Z

class Solution {
    public void reverseString(char[] s) {
        int start = 0, end = s.length-1;
        while(start < end){
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }
    }
}