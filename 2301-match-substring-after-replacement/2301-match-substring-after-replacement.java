class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII table covers uppercase, lowercase, and digits (0-127)
        boolean[][] canReplace = new boolean[128][128];
        
        // A character can always match itself (zero replacements)
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Populate valid replacements from mappings
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Check every possible starting position in s
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                if (!canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}