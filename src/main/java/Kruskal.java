import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Kruskal {
    public static MSTResult run(Graph g) {
        MSTResult res = new MSTResult();
        long start = System.nanoTime();
        List<Edge> edges = new ArrayList<>(g.edges);
        final long[] ops = {0};
        Collections.sort(edges, Comparator.comparingInt(o -> o.weight));
        ops[0] += Math.max(0, edges.size() - 1);
        UnionFind uf = new UnionFind(g.nodes);
        List<Edge> mst = new ArrayList<>();
        double total = 0;
        for (Edge e : edges) {
            ops[0]++;
            String u = e.from;
            String v = e.to;
            String ru = uf.find(u);
            String rv = uf.find(v);
            if (ru == null || rv == null) continue;
            if (!ru.equals(rv)) {
                boolean united = uf.union(ru, rv);
                if (united) {
                    mst.add(e);
                    total += e.weight;
                }
            }
            if (mst.size() == g.nodes.size() - 1) break;
        }
        res.mst_edges = mst;
        if (mst.size() != g.nodes.size() - 1) res.total_cost = null;
        else res.total_cost = total;
        res.operations_count = ops[0] + uf.ops;
        res.execution_time_ms = (System.nanoTime() - start) / 1_000_000.0;
        return res;
    }
}
