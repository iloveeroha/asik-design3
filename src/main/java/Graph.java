import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    public int id;
    public List<String> nodes = new ArrayList<>();
    public List<Edge> edges = new ArrayList<>();

    public Map<String, List<Edge>> adjacencyList() {
        Map<String, List<Edge>> adj = new HashMap<>();
        for (String n : nodes) adj.put(n, new ArrayList<>());
        for (Edge e : edges) {
            adj.computeIfAbsent(e.from, k -> new ArrayList<>());
            adj.computeIfAbsent(e.to, k -> new ArrayList<>());
            adj.get(e.from).add(e);
            adj.get(e.to).add(e.reversed());
        }
        return adj;
    }
}
