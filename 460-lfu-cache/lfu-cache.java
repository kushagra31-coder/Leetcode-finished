// 460. LFU Cache (Hard)
// Pattern: design (hashmap + frequency lists) — the map gives O(1) lookup
//          by key; each frequency owns an insertion-ordered set of its
//          keys (least recently used first), and minFreq tracks the
//          lowest frequency present, so eviction is O(1). Every get/put
//          moves the key up one frequency list, to its most-recent end.
// Time: O(1) per get/put   Space: O(capacity)
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

class LFUCache {
    private static class Node {
        int value;
        int freq;

        Node(int value) {
            this.value = value;
            this.freq = 1;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Map<Integer, LinkedHashSet<Integer>> keysByFreq;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.keysByFreq = new HashMap<>();
        this.minFreq = 0;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        touch(key, node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            touch(key, node);
            return;
        }
        if (map.size() == capacity) {
            LinkedHashSet<Integer> minKeys = keysByFreq.get(minFreq);
            int evictKey = minKeys.iterator().next();
            minKeys.remove(evictKey);
            map.remove(evictKey);
        }
        map.put(key, new Node(value));
        keysByFreq.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    private void touch(int key, Node node) {
        LinkedHashSet<Integer> oldKeys = keysByFreq.get(node.freq);
        oldKeys.remove(key);
        if (oldKeys.isEmpty() && node.freq == minFreq) {
            minFreq++;
        }
        node.freq++;
        keysByFreq.computeIfAbsent(node.freq, f -> new LinkedHashSet<>())
                .add(key);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
