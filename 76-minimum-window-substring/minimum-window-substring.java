// 76. Minimum Window Substring (Hard)
// Pattern: sliding window + frequency counts (have/need)
// Time: O(|s| + |t|)  Space: O(1) for the fixed alphabet
class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int required = 0;
        for (int v : need) if (v > 0) required++;

        int[] window = new int[128];
        int formed = 0;
        int bestLen = Integer.MAX_VALUE, bestStart = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c]++;
            if (need[c] > 0 && window[c] == need[c]) formed++;
            while (formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char d = s.charAt(left++);
                window[d]--;
                if (need[d] > 0 && window[d] < need[d]) formed--;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
