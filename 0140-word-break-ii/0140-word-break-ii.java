import java.util.*;

class Solution {
    private Map<Integer, List<String>> memo = new HashMap<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        return dfs(s, 0, wordSet);
    }

    private List<String> dfs(String s, int start, Set<String> wordSet) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> validSentences = new ArrayList<>();

        if (start == s.length()) {
            validSentences.add("");
            return validSentences;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (wordSet.contains(word)) {
                List<String> subSentences = dfs(s, end, wordSet);
                for (String subSentence : subSentences) {
                    validSentences.add(word + (subSentence.isEmpty() ? "" : " ") + subSentence);
                }
            }
        }

        memo.put(start, validSentences);
        return validSentences;
    }
}