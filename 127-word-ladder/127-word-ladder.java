// 127. Word Ladder — Hard
// Pattern: BFS with wildcard patterns.
// Two words are one step apart when they differ in exactly one position,
// so every word is indexed under its L wildcard patterns (e.g. "h*t").
// BFS from beginWord over these patterns finds the shortest ladder;
// the first time endWord is reached, its level is the answer.
// Time: O(N * L^2) (N words, L word length), Space: O(N * L).

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        int len = beginWord.length();
        Map<String, List<String>> patterns = new HashMap<>();
        for (String word : wordSet) {
            for (int i = 0; i < len; i++) {
                String key = word.substring(0, i) + '*' + word.substring(i + 1);
                patterns.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
            }
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        Set<String> seen = new HashSet<>();
        seen.add(beginWord);
        int steps = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int k = 0; k < levelSize; k++) {
                String word = queue.poll();
                for (int i = 0; i < len; i++) {
                    String key = word.substring(0, i) + '*' + word.substring(i + 1);
                    for (String next : patterns.getOrDefault(key, List.of())) {
                        if (next.equals(endWord)) {
                            return steps + 1;
                        }
                        if (seen.add(next)) {
                            queue.offer(next);
                        }
                    }
                }
            }
            steps++;
        }
        return 0;
    }
}
