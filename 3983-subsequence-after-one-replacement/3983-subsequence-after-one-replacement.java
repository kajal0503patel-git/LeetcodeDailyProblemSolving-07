class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Quick optimization: s cannot be a subsequence of t if s is longer
        if (n > m) {
            return false;
        }
        
        // pref[i] = minimum length of prefix of t needed to match s[0...i-1]
        // Use m + 1 to represent "impossible"
        int[] pref = new int[n + 1];
        pref[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i + 1] = j + 1;
                j++;
            } else {
                pref[i + 1] = m + 1;
            }
        }
        
        // Case 0: Already a subsequence with 0 replacements
        if (pref[n] <= m) {
            return true;
        }
        
        // suff[i] = maximum starting index in t to match suffix s[i...n-1]
        // Use -1 to represent "impossible"
        int[] suff = new int[n + 1];
        suff[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1;
            }
        }
        
        // Case 1: Try replacing character at index i in s (0 <= i < n)
        // We need at least 1 character available in t between pref[i] and suff[i + 1] - 1
        for (int i = 0; i < n; i++) {
            if (pref[i] < suff[i + 1]) {
                return true;
            }
        }
        
        return false;
    }
}