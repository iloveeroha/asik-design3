import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static class InputGraph {
        public int id;
        public List<String> nodes;
        public List<Edge> edges;
    }

    public static void main(String[] args) throws Exception {
        String inputFile = "input.json";

        Gson gson = new GsonBuilder().create();
        Reader reader = new FileReader(inputFile);
        JsonElement je = JsonParser.parseReader(reader);
        JsonObject jo = je.getAsJsonObject();

        Type listType = new TypeToken<List<InputGraph>>(){}.getType();
        List<InputGraph> ig = gson.fromJson(jo.get("graphs"), listType);

        List<OutputWriter.Entry> entries = new ArrayList<>();

        for (InputGraph in : ig) {
            Graph g = new Graph();
            g.id = in.id;
            g.nodes = in.nodes != null ? in.nodes : new ArrayList<>();
            g.edges = in.edges != null ? in.edges : new ArrayList<>();

            MSTResult primRes = Prim.run(g);
            MSTResult kruskalRes = Kruskal.run(g);

            OutputWriter.Entry e = new OutputWriter.Entry();
            e.graph_id = g.id;

            Map<String, Integer> stats = new HashMap<>();
            stats.put("vertices", g.nodes.size());
            stats.put("edges", g.edges.size());

            e.input_stats = stats;
            e.prim = primRes;
            e.kruskal = kruskalRes;

            entries.add(e);
        }

        OutputWriter.write("output.json", entries);
    }
}
