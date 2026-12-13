// 567. Permutation in String (Medium)
// Pattern: sliding window + frequency array — a fixed-size window over s2
//          whose letter counts are compared against s1's counts.
// Time: O(n)   Space: O(1) (two 26-letter count arrays)
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        if (m > n) {
            return false;
        }
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < m; i++) {
            need[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }
        if (matches(need, window)) {
            return true;
        }
        for (int i = m; i < n; i++) {
            window[s2.charAt(i) - 'a']++;       // letter entering the window
            window[s2.charAt(i - m) - 'a']--;   // letter leaving the window
            if (matches(need, window)) {
                return true;
            }
        }
        return false;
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
