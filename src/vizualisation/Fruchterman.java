package vizualisation;

import java.util.*;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import graphes.Graph;
import model.Edge;
import model.Node;

/**
 * La classe Fruchterman permet d'implémenter l'algorithme de force de Fruchterman-Reingold consistant en la visualisation d'un graphe.
 * 
 * @param width       Largeur de la fenêtre (cadre de la visualisation).
 * @param lenght      Hauteur de la fenêtre (cadre de la visualisation).
 * @param ourGraph    Le Graphe sur lequel, l'algorithme est appliqué.
 * @param iterations  le nombre d'itérations de l'algorithme.
 * @param temperature la température permettant de stabiliser les noeuds.
 * 
 * @requires width > 0 && length > 0
 * 
 * @author bright Gle , ilyass Boukho and Zakiath Toukourou
 */
public class Fruchterman {
    private double width;
    private double length;
    private Set<Node> nodeSet;
    private Set<Edge> edgeSet;
    private int iterations;
    private double temperature;
    private Map<Node, Vector2D> pos;
    private Map<Node, Vector2D> disp;

    public Fruchterman(double width, double length, Graph ourGraph, int iterations, double temperature) {
        this.width = width;
        this.length = length;
        this.nodeSet = new HashSet<>();
        this.edgeSet = new HashSet<>();
        this.iterations = iterations;
        this.temperature = temperature;
        this.pos = new HashMap<>();
        this.disp = new HashMap<>();

        if (ourGraph.getAllNode() != null) {
            this.nodeSet.addAll(ourGraph.getAllNode().values());
        }

        for (Node eachNode : nodeSet) {
            if (eachNode.getEdges() != null) {
                this.edgeSet.addAll(eachNode.getEdges());
            }
        }

        initialisationPosition();
    }

    public double getWidth() {
        return this.width;
    }

    public double getLength() {
        return this.length;
    }

    public int getIterations() {
        return this.iterations;
    }

    public double getTemperature() {
        return this.temperature;
    }

    public Map<Node, Vector2D> getPos() {
        return this.pos;
    }

    public Set<Edge> getEdgeSet() {
        return edgeSet;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void setIterations(int iterations) {
        this.iterations = iterations;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }


    double area = this.width * this.length;
    double optimalDistance = Math.sqrt(area / Math.abs(this.nodeSet.size()));


    private void initialisationPosition() {
        Random rd = new Random();
        for (Node node : nodeSet) {
            double x = rd.nextDouble() * width;
            double y = rd.nextDouble() * length;
            pos.put(node, new Vector2D(x, y));
        }
    }


    /**
     * la méthode attractiveForce() calcule la force attractive entre deux noeuds.
     * 
     * @requires distance >0
     * @ensures resultat > 0
     * @param distance de type double, est la distance entre deux noeuds. 
     * @return la force attractive entre deux noeuds.
     */
    public double attractiveForce(double distance) {
        return Math.pow(distance, 2) / optimalDistance;
    }

    /**
     * repulsiveForce calcule la force répulsive entre deux noeuds.
     * 
     * @requires distance > 0
     * @ensures resultat > 0
     * @param distance de type double, est la distance entre deux noeuds. 
     * @return la force repulsive entre deux noeuds.
     */

    public double repulsiveForce(double distance) {
        return Math.pow(optimalDistance, 2) / distance;
    }

    /**
     * divNorm effectue la division d'un vecteur par sa norme.
     * @param vector un point ou un vecteur avec des coordonnés x et y 
     * @param normVector la norme de Vector
     * @return le produit scalaire entre le vecteur et l'inverse de sa norme.
     */

    public Vector2D divNorm(Vector2D vector, double normVector) {
        return vector.scalarMultiply(1 / normVector);
    }

    public void applicationFruchterman() {

        
        for (int i = 1; i <= iterations; i++) {
            for (Node v : nodeSet) {
                disp.put(v, new Vector2D(0, 0));
                for (Node u : nodeSet) {
                    if (u.equals(v) == false) {

                        Vector2D posV = pos.get(v);
                        Vector2D posU = pos.get(u);
                        Vector2D delta = posV.subtract(posU);

                        double normDelta = delta.getNorm();
                        Vector2D deltaDivNormDelta = divNorm(delta, normDelta);

                        disp.put(v, disp.get(v).add(deltaDivNormDelta.scalarMultiply(repulsiveForce(normDelta))));

                    }
                }
            }


            for (Edge e : edgeSet) {
                Node v = e.getSourceNode();
                Node u = e.getDestinationNode();

                Vector2D delta = pos.get(v).subtract(pos.get(u));
                double normDelta = delta.getNorm();
                Vector2D deltaDivNormDelta = divNorm(delta, normDelta);

                disp.put(v, disp.get(v).subtract(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta))));
                disp.put(u, disp.get(u).add(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta))));
            }

        }
    }

}
