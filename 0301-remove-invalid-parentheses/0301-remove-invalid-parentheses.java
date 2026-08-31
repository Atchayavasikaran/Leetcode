import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<String> removeInvalidParentheses(String s) {
        int leftRemove = 0;
        int rightRemove = 0;
        
        // Step 1: Count the minimum number of '(' and ')' to remove
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                leftRemove++;
            } else if (s.charAt(i) == ')') {
                if (leftRemove > 0) {
                    leftRemove--; // A matching pair is found
                } else {
                    rightRemove++; // Unmatched closing parenthesis
                }
            }
        }
        
        // Use a HashSet to automatically prevent duplicate valid strings
        Set<String> validExpressions = new HashSet<>();
        
        // Step 2: Backtrack to generate all valid combinations
        backtrack(s, 0, leftRemove, rightRemove, 0, 0, new StringBuilder(), validExpressions);
        
        return new ArrayList<>(validExpressions);
    }
    
    private void backtrack(String s, int index, int leftRemove, int rightRemove, 
                           int leftCount, int rightCount, StringBuilder current, 
                           Set<String> validExpressions) {
        
        // Base Case: Reached the end of the string
        if (index == s.length()) {
            if (leftRemove == 0 && rightRemove == 0) {
                validExpressions.add(current.toString());
            }
            return;
        }
        
        char c = s.charAt(index);
        int len = current.length();
        
        // Option 1: Remove the current character (if it's a parenthesis we need to remove)
        if ((c == '(' && leftRemove > 0) || (c == ')' && rightRemove > 0)) {
            backtrack(s, index + 1, 
                      leftRemove - (c == '(' ? 1 : 0), 
                      rightRemove - (c == ')' ? 1 : 0), 
                      leftCount, rightCount, current, validExpressions);
        }
        
        // Option 2: Keep the current character
        current.append(c);
        
        if (c != '(' && c != ')') {
            // It's a letter, just move forward
            backtrack(s, index + 1, leftRemove, rightRemove, leftCount, rightCount, current, validExpressions);
        } else if (c == '(') {
            // Keep the opening parenthesis
            backtrack(s, index + 1, leftRemove, rightRemove, leftCount + 1, rightCount, current, validExpressions);
        } else if (rightCount < leftCount) {
            // Keep the closing parenthesis (only valid if we have unmatched left parentheses)
            backtrack(s, index + 1, leftRemove, rightRemove, leftCount, rightCount + 1, current, validExpressions);
        }
        
        // Backtrack: Undo the append for the next recursive branch
        current.setLength(len);
    }
}