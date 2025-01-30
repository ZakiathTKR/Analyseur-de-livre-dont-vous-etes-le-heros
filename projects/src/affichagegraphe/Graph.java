package affichagegraphe;

import java.util.*;

public class Graph {

    private Map<Integer, Node> nodes;
    private List<Edge> edges;

    public Graph() {
        this.nodes = new HashMap<>();
        this.edges = new ArrayList<>();
    }

    public void addNode(Node node) {
        nodes.put(node.getId(), node);
    }

    public void addEdge(int sourceId, int destinationId) {
        Node source = nodes.get(sourceId);
        Node destination = nodes.get(destinationId);

        if (source == null || destination == null) {
            throw new IllegalArgumentException("Source or destination node not found");
        }

        edges.add(new Edge(source, destination));
    }

    public Node getNode(int id) {
        return nodes.get(id);
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public Map<Integer, Node> getNodes() {
        return nodes;
    }

    @Override
    public String toString() {
        return "Graph{" +
                "nodes=" + nodes.values() +
                ", edges=" + edges +
                '}';
    }
}

