package graphes;

import java.util.*;

public class Graph {

    private Map<Integer, Node> nodes;
    

    public Graph() {
        this.nodes = new HashMap<>();
       
    }

    public void addNode(Node node) {
        nodes.put(node.getId(), node);
    }


    public Node getNode(int id) {
        return nodes.get(id);
    }


    public Map<Integer, Node> getNodes() {
        return nodes;
    }

    @Override
    public String toString() {
        return "Graph{" +
                "nodes=" + nodes.values() +
                '}';
    }
}


