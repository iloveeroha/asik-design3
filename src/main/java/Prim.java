import java.util.*;

public class Prim {
    public static MSTResult run(Graph g) {
        MSTResult res = new MSTResult();
        long ops = 0;
        long start = System.nanoTime();
        if (g.nodes.isEmpty()) {
            res.total_cost = 0.0;
            res.execution_time_ms = (System.nanoTime() - start) / 1_000_000.0;
            res.operations_count = ops;
            return res;
        }
        Map<String, List<Edge>> adj = g.adjacencyList();
        Set<String> inMST = new HashSet<>();
        Map<String, Integer> key = new HashMap<>();
        Map<String, Edge> parentEdge = new HashMap<>();
        for (String v : adj.keySet()) key.put(v, Integer.MAX_VALUE);
        String startNode = g.nodes.isEmpty() ? key.keySet().iterator().next() : g.nodes.get(0);
        key.put(startNode, 0);
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(key::get));
        pq.addAll(key.keySet());
        while (!pq.isEmpty()) {
            String u = pq.poll();
            if (u == null) break;
            if (!inMST.add(u)) continue;
            for (Edge e : adj.getOrDefault(u, Collections.emptyList())) {
                ops++;
                String v = e.to;
                if (!inMST.contains(v) && e.weight < key.getOrDefault(v, Integer.MAX_VALUE)) {
                    key.put(v, e.weight);
                    parentEdge.put(v, new Edge(u, v, e.weight));
                    pq.remove(v);
                    pq.add(v);
                }
            }
        }
        List<Edge> mst = new ArrayList<>();
        double total = 0;
        for (Map.Entry<String, Edge> en : parentEdge.entrySet()) {
            mst.add(en.getValue());
            total += en.getValue().weight;
        }
        if (mst.size() != key.size() - 1) res.total_cost = null;
        else res.total_cost = total;
        res.mst_edges = mst;
        res.operations_count = ops;
        res.execution_time_ms = (System.nanoTime() - start) / 1_000_000.0;
        return res;
    }
}
