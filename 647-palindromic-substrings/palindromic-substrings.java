// 647. Palindromic Substrings (Medium)
// Pattern: expand around center — every palindrome has a center, either a
//          single character (odd length) or the gap between two characters
//          (even length). Expand outward from all 2n - 1 centers and count
//          each successful expansion as one palindromic substring.
// Time: O(n^2)   Space: O(1)
class Solution {
    public int countSubstrings(String s) {
        int total = 0;
        for (int center = 0; center < s.length(); center++) {
            total += expand(s, center, center);     // odd-length palindromes
            total += expand(s, center, center + 1); // even-length palindromes
        }
        return total;
    }

    private int expand(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
