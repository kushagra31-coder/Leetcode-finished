// 332. Reconstruct Itinerary (Hard)
// Pattern: Eulerian path (Hierholzer) — tickets are directed edges; use
// every ticket exactly once starting from "JFK". Keep each airport's
// destinations in a min-heap so the lexicographically smallest itinerary
// comes out, and add an airport to the answer only after all its outgoing
// tickets are used (post-order), then reverse.
// Time: O(E * log E)   Space: O(E)
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> ticket : tickets) {
            graph.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>())
                 .offer(ticket.get(1));
        }
        List<String> route = new ArrayList<>();
        dfs("JFK", graph, route);
        Collections.reverse(route);
        return route;
    }

    private void dfs(String airport,
                     Map<String, PriorityQueue<String>> graph,
                     List<String> route) {
        PriorityQueue<String> next = graph.get(airport);
        while (next != null && !next.isEmpty()) {
            dfs(next.poll(), graph, route);
        }
        route.add(airport);
    }
}
