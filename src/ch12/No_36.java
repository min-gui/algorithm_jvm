package ch12;

import java.util.*;

public class No_36 {

    static void main() {

        Solution solution = new Solution();
        solution.letterCombinations("234");
    }

    static class Solution {
        public List<String> letterCombinations(String digits) {
            List<String> result = new ArrayList<>();
            if (digits == null || digits.length() == 0) {
                return result;
            }

            Map<Character, List<String>> map = new HashMap<>();
            map.put('2', Arrays.asList("a", "b", "c"));
            map.put('3', Arrays.asList("d", "e", "f"));
            map.put('4', Arrays.asList("g", "h", "i"));
            map.put('5', Arrays.asList("j", "k", "l"));
            map.put('6', Arrays.asList("m", "n", "o"));
            map.put('7', Arrays.asList("p", "q", "r", "s"));
            map.put('8', Arrays.asList("t", "u", "v"));
            map.put('9', Arrays.asList("w", "x", "y", "z"));
            dfs(0, digits, map, "", result);
            return result;
        }

        public void dfs(int idx,
                        String digits,
                        Map<Character, List<String>> map,
                        String prevSb,
                        List<String> result) {
            List<String> alphabets = map.get(digits.charAt(idx));

            for (String s : alphabets) {
                if (idx < digits.length() - 1) {
                    dfs(idx + 1, digits, map, prevSb + s, result);
                } else {
                    result.add(prevSb + s);
                }
            }
        }
    }
}
