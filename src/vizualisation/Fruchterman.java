package vizualisation;

import model.Node;
import model.Edge;
import java.util.*;

/**
 * This class implements the Fruchterman-Reingold algorithm.
 * This algorithm calculates the position of each node
 * by applying repulsive forces between nodes and attractive forces between edges.
 */
public class Fruchterman {

    private double width;
    private double length;
    private double area;
    private List<Node> nodes;
    private List<Edge> edges;
    private double k;
    private double temperature;

    public Fruchterman(double width, double length, List<Node> nodes, List<Edge> edges, double temperature) {
        this.width = width;
        this.length = length;
        this.nodes = nodes;
        this.edges = edges;
        this.k = Math.sqrt(width * length / nodes.size());
        this.temperature = temperature;
        this.positions = new HashMap<>();
        
        // Initialize node positions randomly
        Random rand = new Random();
        for (Node node : nodes) {
            positions.put(node, new Point(rand.nextDouble() * width, rand.nextDouble() * length));
        }
    }

    private double fa(double x) {
        return x * x / k;
    }

    private double fr(double x) {
        return k * k / x;
    }

    private void cool() {
        this.temperature *= 0.95;
    }

    public void run(int iterations) {
        for (int i = 0; i < iterations; i++) {
            // Calculate repulsive forces
            for (Node v : nodes) {
                for (Node u : nodes) {
                    if (u != v) {
                        double dist = 1.0; // Placeholder distance calculation
                        double force = fr(dist);
                    }
                }
            }

            // Calculate attractive forces
            for (Edge e : edges) {
                Node source = e.getSourceNode();
                Node dest = e.getDestinationNode();
                double dist = 1.0; // Placeholder distance calculation
                double force = fa(dist);
            }
            
            cool();
            }
            
            // Print final positions
        for (Map.Entry<Node, Point> entry : positions.entrySet()) {
            Node node = entry.getKey();
            Point pos = entry.getValue();
            System.out.println("Node " + node.getId() + " at position: (" + pos.x + ", " + pos.y + ")");
        
        }
    }
}

   

