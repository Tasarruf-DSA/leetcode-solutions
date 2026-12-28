// Problem: Valid Anagram
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/valid-anagram/
// Solved on: 2026-12-28T08:44:20.360Z

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] count = new int[26];

        //filling the bucket
        for(int i  = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++;
        }

        //empty the buckets
        for(int i = 0; i < t.length(); i++){
            count[t.charAt(i) - 'a']--;
        }

        for(int c : count){
            if(c != 0){
                return false;
            }
        }
        return true;
    }
}