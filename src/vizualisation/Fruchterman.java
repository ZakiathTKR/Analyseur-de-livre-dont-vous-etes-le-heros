package vizualisation;


import java.util.*;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import graphes.Graph;
import model.Edge;
import model.Node;


/**
 * Fruchterman permet d'appliquer l'algorithme de fruchterman-reinngold à l'ensemble des noeuds et arêtes.
 * @param width largeur de la fenêtre.
 * @param lenght hauteur de la fenêtre.
 * @param ourGraph le graphe sur lequel appliqué l'algorithme de force.
 * @param iterations le nombre d'iterations de l'algorithme.
 * @param temperature la température permettant de stabiliser les noeuds.
 * 
 * @requires width > 0 && length > 0
 */
public class Fruchterman{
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
            if(eachNode.getEdges()!= null){
                this.edgeSet.addAll(eachNode.getEdges());
            } 
        }
    }


    public double getWidth() {
        return this.width;
    }

    public double getLength() {
        return this.length;
    }

    public int getIterations(){
        return this.iterations;
    }

    public double getTemperature(){
        return this.temperature;
    }

    public Map<Node, Vector2D> getPos(){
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

    public void setIterations(int iterations){
        this.iterations = iterations;
    }

    public void setTemperature(double temperature){
       this.temperature = temperature; 
    }



    /**
     * @param optimalDistance la distance optimale entre les noeuds.
     */

    double area = this.width * this.length;
    double optimalDistance = Math.sqrt(area / Math.abs(this.nodeSet.size()));

    /**
     * initialisationPosition permet de donner des positions aléatoires aux noeuds au debut
     * de l'algorithme
     */
    public void initialisationPosition() {
        Random rd = new Random();
        for (Node node : nodeSet) {
            double x = rd.nextDouble() * width;
            double y = rd.nextDouble() * length;
            pos.put(node, new Vector2D(x, y));
        }
    }

    public Vector2D multiplyPointByAera(Vector2D point, double aera) {
        Vector2D result = point.scalarMultiply(aera); 
        return result; 
    }


    public Vector2D frAppyWithDelta(Vector2D delt, Double area, Double normD, Set<Node> ensNode) {
        Vector2D deltaApplyArea = multiplyPointByAera(delt, area);
        double sizeNodeWithNorm = ensNode.size() * normD;
        Vector2D result = deltaApplyArea.scalarMultiply(1 / sizeNodeWithNorm); 

        return result; 
    }

    /**
     * attractivefrApply 
     * @param distBetw2Node
     * @return
     */
    public double attractivefrApply(double distBetw2Node) {
        return Math.pow(distBetw2Node, 2) / optimalDistance;
    }

    /**
     * repulsivefrApply
     * @param distBetw2Nodes
     * @return
     */
    public double repulsivefrApply(double distBetw2Nodes) {
        return Math.pow(optimalDistance, 2) / distBetw2Nodes;
    }
    

    public void applicationFruchterman() {

        // calculate repulsive forces.

        for (int i = 1; i <= iterations; i++) {
            for (Node v : nodeSet) { 
                disp.put(v, new Vector2D(0, 0));
                for (Node u : nodeSet) { 
                    if (u.equals(v) == false) {

                        Vector2D posV = pos.get(v);
                        Vector2D posU = pos.get(u);
                        Vector2D delta = posV.subtract(posU);

                        double normDelta = delta.getNorm(); 

                        disp.put(v, disp.get(v).add(frAppyWithDelta(delta, area, normDelta, nodeSet)));          

                    }
                }
            }

            // calculate attractive forces

        }
    }

}


   

