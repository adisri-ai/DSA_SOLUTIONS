// Question  
// You are given two strings s and sub. You are also given a 2D character array mappings where mappings[i] = [oldi, newi] 
// indicates that you may perform the following operation any number of times:
// Replace a character oldi of sub with newi.
// Each character in sub cannot be replaced more than once.
// Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings. Otherwise, return false.
// A substring is a contiguous non-empty sequence of characters within a string.  

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n1 = s.length();
        int n2 = sub.length();

        boolean[][] mp = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) {
            mp[mappings[i][0]][mappings[i][1]] = true;
        }

        boolean[][] dp = new boolean[n1 + 1][n2 + 1];
        for (int i = 0; i <= n1; i++) {
            dp[i][n2] = true;
        }

        for (int i = n1 - 1; i >= 0; i--) {
            for (int j = n2 - 1; j >= 0; j--) {
                if (s.charAt(i) == sub.charAt(j) ||
                    mp[sub.charAt(j)][s.charAt(i)]) {
                    dp[i][j] = dp[i + 1][j + 1];
                }
            }
        }
        for(int i = 0 ; i<n1 ; ++i) if(dp[i][0]) return true;
        return false;
    }
}
