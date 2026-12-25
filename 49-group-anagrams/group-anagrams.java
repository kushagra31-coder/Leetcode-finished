// 49. Group Anagrams (Medium)
// Pattern: hashing with sorted key — anagrams share the same letters, so
//          sorting each string's characters gives a canonical key; group
//          every string under its key in a hash map.
// Time: O(n * k log k) for n strings of length up to k   Space: O(n * k)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }
}
