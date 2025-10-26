import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OutputWriter {
    public static class Entry {
        public int graph_id;
        public Map<String, Integer> input_stats;
        public MSTResult prim;
        public MSTResult kruskal;
    }

    public static void write(String filename, List<Entry> entries) throws Exception {
        Map<String, Object> root = new HashMap<>();
        root.put("results", entries);
        Gson g = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write(g.toJson(root));
        }
    }
}
