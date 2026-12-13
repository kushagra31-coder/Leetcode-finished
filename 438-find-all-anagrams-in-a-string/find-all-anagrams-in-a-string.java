// 438. Find All Anagrams in a String (Medium)
// Pattern: sliding window + frequency array — a fixed-size window over s
//          whose letter counts are compared against p's counts at each step.
// Time: O(n)   Space: O(1) besides the output list (two 26-letter arrays)
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int m = p.length(), n = s.length();
        if (m > n) {
            return result;
        }
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < m; i++) {
            need[p.charAt(i) - 'a']++;
            window[s.charAt(i) - 'a']++;
        }
        if (matches(need, window)) {
            result.add(0);
        }
        for (int i = m; i < n; i++) {
            window[s.charAt(i) - 'a']++;       // letter entering the window
            window[s.charAt(i - m) - 'a']--;   // letter leaving the window
            if (matches(need, window)) {
                result.add(i - m + 1);
            }
        }
        return result;
    }

    private boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
