import java.util.*;

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, memo);
    }

    private List<String> dfs(String s, int start, Set<String> dict,
            Map<Integer, List<String>> memo) {
        if (memo.containsKey(start))
            return memo.get(start);

        List<String> result = new ArrayList<>();

        if (start == s.length()) { // reached the end: one empty sentence
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (dict.contains(word)) {
                for (String rest : dfs(s, end, dict, memo)) {
                    result.add(rest.isEmpty() ? word : word + " " + rest);
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}