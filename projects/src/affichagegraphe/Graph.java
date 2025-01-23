package affichagegraphe;

import java.util.List;

public class Graph implements Node {
    private Node start;
    private Node end;
    private List<Node> graph;

    public Graph(List<Noeud> plan) {
        this.graph = plan;
        this.start = plan.get(0); 
        this.end = plan.get(plan.size() - 1);  
    }

    public Noeud getStart() {
        return this.start;
    }

    public Noeud getEnd() {
        return this.end;
    }

    public Noeud getNode(int index) {
        return this.graph.get(index);
    }

    public void showGraph() {
        for (int i = 0; i < graph.size(); i++) {
            Noeud currentNode = graph.get(i);
            if (currentNode != null) {
                System.out.println(i);
                System.out.println("->");
            } else {
                System.out.println(i);
                System.out.println("|_");
            }
        }
    }
}
