// Problem: Longest Common Prefix
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/longest-common-prefix/
// Solved on: 2026-12-31T10:47:49.551Z

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];

        for(int i = 0; i < first.length(); i++){
            char ch = first.charAt(i);

            for(int j = 1; j < strs.length; j++){
                if(i >= strs[j].length() || strs[j].charAt(i) != ch){
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }
}