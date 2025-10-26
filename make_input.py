import json
import random

def generate_graph(graph_id, num_nodes, edge_density=0.5):
    nodes = [str(i) for i in range(1, num_nodes + 1)]
    edges = []

    for i in range(num_nodes):
        for j in range(i + 1, num_nodes):
            if random.random() < edge_density:
                edges.append({
                    "from": nodes[i],
                    "to": nodes[j],
                    "weight": random.randint(1, 20)
                })

    return {"id": graph_id, "nodes": nodes, "edges": edges}


def main():
    data = {
        "graphs": [
            generate_graph(1, 5, 0.7),   # маленький граф
            generate_graph(2, 8, 0.6),   # средний граф
            generate_graph(3, 12, 0.5)   # большой граф
        ]
    }

    with open("input.json", "w", encoding="utf-8") as f:
        json.dump(data, f, indent=4, ensure_ascii=False)

    print("Файл input.json успешно создан!")


if __name__ == "__main__":
    main()
