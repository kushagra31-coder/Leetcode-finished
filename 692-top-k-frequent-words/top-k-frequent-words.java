// 692. Top K Frequent Words (Medium)
// Pattern: heap with tie-breaking — count frequencies, then keep a size-k
//          min-heap whose top is the weakest kept word: lowest frequency,
//          and on a tie the lexicographically largest word (it ranks last).
//          Polling the heap and reversing gives frequency descending, then
//          lexicographical ascending.
// Time: O(n + m log k) for n words, m distinct   Space: O(m)
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.merge(word, 1, Integer::sum);
        }

        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int byFreq = Integer.compare(freq.get(a), freq.get(b));
            if (byFreq != 0) {
                return byFreq;
            }
            return b.compareTo(a);
        });

        for (String word : freq.keySet()) {
            heap.offer(word);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        List<String> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }
        Collections.reverse(result);
        return result;
    }
}
