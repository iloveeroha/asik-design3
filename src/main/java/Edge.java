import java.util.Objects;

public class Edge {
    public String from;
    public String to;
    public int weight;

    public Edge() {}

    public Edge(String from, String to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public Edge reversed() {
        return new Edge(this.to, this.from, this.weight);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Edge)) return false;
        Edge edge = (Edge) o;
        return weight == edge.weight &&
                ((Objects.equals(from, edge.from) && Objects.equals(to, edge.to)) ||
                        (Objects.equals(from, edge.to) && Objects.equals(to, edge.from)));
    }

    @Override
    public int hashCode() {
        String a = from.compareTo(to) <= 0 ? from + "|" + to : to + "|" + from;
        return Objects.hash(a, weight);
    }
}
