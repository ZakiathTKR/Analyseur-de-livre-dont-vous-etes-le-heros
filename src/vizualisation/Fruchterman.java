package vizualisation;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D; // pour la manipulation des vecteurs à deux dimensions.
import java.util.*;

import model.*;
import observers.AbstractListenableModel;

/**
 * La classe Fruchterman permet d'implémenter l'algorithme de force de
 * Fruchterman-Reingold consistant en la visualisation d'un graphe.
 * 
 * @author bright Gle , ilyass Boukho and Zakiath Toukourou
 */
public class Fruchterman extends AbstractListenableModel {
    private double width;
    private double height;
    private Graph graph;
    private Set<Node> nodeSet;
    private Set<Edge> edgeSet;
    private int iterations;
    private double temperature;
    private double optimalDistance;
    private double area;
    private Map<Node, Vector2D> pos;
    private Map<Node, Vector2D> disp;

    /**
     * Le constructeur Fruchterman instancie un algorithme de Fruchterman-reingold
     * 
     * @param width       Largeur de la fenêtre
     * @param height      Hauteur de la fenêtre.
     * @param graph       Le Graphe sur lequel, l'algorithme est appliqué.
     * @param iterations  Le nombre d'itérations de l'algorithme.
     * @param temperature La température permettant de stabiliser les noeuds.
     * @requires width != null && height != null.
     * @requires graph != null && iterations > 0 && temperature > 0.
     * @return initialise les noeuds à des positions aléatoires dans un espace 2D.
     */

    public Fruchterman(double width, double height, Graph graph, int iterations, double temperature) {
        this.width = width;
        this.height = height;
        this.graph = graph;
        this.nodeSet = new HashSet<>();
        this.edgeSet = new HashSet<>();
        this.iterations = iterations;
        this.temperature = temperature;

        this.area = this.width * this.height; // l'aire de la fenetre graphique
        this.pos = new HashMap<>(); // collection contenant les positions de chaque noeuds

        this.disp = new HashMap<>(); // collection contenant un vecteur de déplacement de chaque noeud.

        if (graph.getAllNode().isEmpty()) {
            System.out.println("Le graphe ne contient aucun noeud.");
            System.exit(1);
        }

        for (Node node : graph.getAllNode().values()) {
            this.nodeSet.add(node);
        }

        for (Node node : nodeSet) {
            if (node.getEdges() != null) {
                edgeSet.addAll(node.getEdges());
            }
        }
        this.optimalDistance = Math.sqrt(area / this.nodeSet.size());
        initialisationPosition();

    }

    private void initialisationPosition() {
        Random rd = new Random(3);
        for (Node node : nodeSet) {
            double x = rd.nextDouble() * width;
            double y = rd.nextDouble() * height;
            pos.put(node, new Vector2D(x, y));
        }
    }

    /**
     * methode permettant de recupérer la largeur de la fenếtre.
     * 
     * @return la largeur de la fenetre, de type double.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * méthode qui modifie la largeur de la fenêtre.
     * 
     * @param width une variable de type double qui est la nouvelle valeur de la
     *              largeur de fenètre.
     */
    public void setWidth(double width) {
        this.width = width;
    }

    /**
     * methode permettant de recupérer la hauteur de la fenếtre.
     * 
     * @return la hauteur de la fenêtre, de type double.
     */
    public double getheight() {
        return this.height;
    }

    /**
     * méthode qui modifie la hauteur de la fenêtre.
     * 
     * @param height une variable de type double qui est la nouvelle hauteur de la
     *               fenetre.
     */
    public void setheight(double height) {
        this.height = height;
    }

    /**
     * permet d'obtenir le nombre d'itérations effectués par l'algorithme.
     * 
     * @return le nombre d'itérations de l'algorithme
     */
    public int getIterations() {
        return iterations;
    }

    /**
     * méthode qui modifie le nombre d'iterations de l'algorithme.
     * 
     * @param iterations une valeur entière.
     */
    public void setIterations(int iterations) {
        this.iterations = iterations;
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

    /**
     * Renvoie le graphe utilisé par l'algorithme.
     * 
     * @return le graphe complet de type Graph.
     */
    public Graph getGraph() {
        return this.graph;
    }

    /**
     * attractiveForce() calcule la force attractive entre deux noeuds.
     * 
     * @param distance une variable de type double représentant la distance entre
     *                 deux noeuds.
     * @requires distance > 0
     * @ensures resultat > 0
     * @return la valeur de la force attractive entre deux noeuds.
     */
    private double attractiveForce(double distance) {
        return Math.pow(distance, 2) / optimalDistance;
    }

    /**
     * repulsiveForce calcule la force répulsive entre deux noeuds.
     * 
     * @param distance de type double, est la distance entre deux noeuds.
     * @requires distance > 0
     * @ensures resultat > 0
     * @return la valeur de la force repulsive entre deux noeuds.
     */

    private double repulsiveForce(double distance) {
        return Math.pow(optimalDistance, 2) / distance;
    }

    /**
     * divNorm effectue la division d'un vecteur par sa norme, ceci permet davantage
     * de normaliser un vecteur.
     * 
     * @param vector     un point ou un vecteur avec des coordonnés x et y
     * @param normVector la norme du vecteur en parametre.
     * @return le produit scalaire entre le vecteur et l'inverse de sa norme.
     */

    private Vector2D divNorm(Vector2D vector, double normVector) {
        return vector.scalarMultiply(1 / normVector);
    }

    /**
     * PAS TRES FONCTIONNELLE.
     * 
     * Methode permettant de gérer le positionnement des noeuds dans le cadre. (à
     * retravailler plus tard)
     */

    /*
     * private void updatePosition() {
     * 
     * double minX = 0, minY = 0;
     * double maxX = this.width, maxY = this.height;
     * 
     * for (Node node : nodeSet) {
     * Vector2D p = pos.get(node);
     * minX = Math.min(minX, p.getX());
     * minY = Math.min(minY, p.getY());
     * maxX = Math.max(maxX, p.getX());
     * maxY = Math.max(maxY, p.getY());
     * }
     * 
     * for (Node node : nodeSet) {
     * Vector2D currentPos = pos.get(node);
     * double newX = currentPos.getX() - minX;
     * double newY = currentPos.getY() - minY;
     * pos.put(node, new Vector2D(newX, newY));
     * }
     * 
     * double scaleX = width / (maxX - minX);
     * double scaleY = height / (maxY - minY);
     * double scale = Math.min(scaleX, scaleY);
     * 
     * for (Node node : nodeSet) {
     * Vector2D currentPos = pos.get(node);
     * double newX = currentPos.getX() * scale;
     * double newY = currentPos.getY() * scale;
     * pos.put(node, new Vector2D(newX, newY));
     * }
     * }
     */

    /**
     * methode appliquant l'algorithme de force sur un graphe.
     */

    public void applicationFruchterman() {

        for (int i = 1; i <= iterations; i++) {

            // Force de répulsions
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

            // Force d'attraction
            for (Edge e : edgeSet) {

                Node v = e.getSourceNode();
                Node u = e.getDestinationNode();

                Vector2D delta;
                if(pos.get(u)== null || pos.get(v)==null ){
                     
                    continue;
                    }else{delta = pos.get(v).subtract(pos.get(u));}
                double normDelta = delta.getNorm();

                Vector2D deltaDivNormDelta = divNorm(delta, normDelta);

                if (normDelta == 0 || Double.isNaN(normDelta)) {
                    continue;
                } else {
                    deltaDivNormDelta = divNorm(delta, normDelta);
                }

                if (Double.isNaN(deltaDivNormDelta.getX()) || Double.isNaN(deltaDivNormDelta.getY())) {
                    System.err.println(" NaN détecté");
                    System.exit(-1);
                }

                Vector2D updateDispV = disp.get(v)
                        .subtract(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta)));
                disp.put(v, updateDispV);
                Vector2D updateDispU;
                if(pos.get(u)== null){
                    continue;   
                }else{
                 updateDispU = disp.get(u).add(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta)));
                }
                disp.put(u, updateDispU);
            }

            for (Node v : nodeSet) {
                Vector2D dispV = disp.get(v);
                double normVdisp = dispV.getNorm();
                Vector2D divNormDisp = divNorm(dispV, normVdisp);
                double minimum = Math.min(normVdisp, temperature);
                pos.put(v, pos.get(v).add(divNormDisp.scalarMultiply(minimum)));
            }

            temperature *= 0.9998;
            fireChangement();

        }
        // updatePosition();
        System.out.println("Fin des itérations");

    }
}
