import json
import matplotlib.pyplot as plt

with open("output.json", "r", encoding="utf-8") as f:
    data = json.load(f)

graphs = data.get("results", data.get("graphs", []))


x = [g["input_stats"]["vertices"] for g in graphs]
prim_time = [g["prim"]["execution_time_ms"] for g in graphs]
kruskal_time = [g["kruskal"]["execution_time_ms"] for g in graphs]


plt.figure(figsize=(8, 5))
plt.plot(x, prim_time, marker="o", label="Prim's Algorithm", color="#1f77b4", linewidth=2)
plt.plot(x, kruskal_time, marker="o", label="Kruskal's Algorithm", color="#ff7f0e", linewidth=2)

plt.title("MST Algorithms Performance Comparison", fontsize=14, fontweight="bold")
plt.xlabel("Number of Vertices", fontsize=12)
plt.ylabel("Execution Time (ms)", fontsize=12)
plt.grid(True, linestyle="--", alpha=0.6)
plt.legend()
plt.tight_layout()


plt.savefig("mst_comparison.png", dpi=300)
plt.close()

print("График сохранён как 'mst_comparison.png'")
