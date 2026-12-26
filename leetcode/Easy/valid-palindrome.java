// Problem: Valid Palindrome
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/valid-palindrome/
// Solved on: 2026-12-26T17:17:56.940Z

class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;

        while (start < end) {
            char left = s.charAt(start);
            char right = s.charAt(end);

            if (!isAlphaNum(left)) {
                start++;
                continue;
            }
            if (!isAlphaNum(right)) {
                end--;
                continue;
            }
            if (Character.toLowerCase(left) != Character.toLowerCase(right)) {
                return false;
            }

            start++;
            end--;
        }
        return true;
    }

    private boolean isAlphaNum(char ch) {
        return (ch >= '0' && ch <= '9') || 
               (Character.toLowerCase(ch) >= 'a' && Character.toLowerCase(ch) <= 'z');
    }
}
