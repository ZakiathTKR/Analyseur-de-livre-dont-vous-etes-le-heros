package vizualisation;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import java.util.*;

import model.*;

/**
 * La classe Fruchterman permet d'implémenter l'algorithme de force de
 * Fruchterman-Reingold consistant en la visualisation d'un graphe.
 * 
 * Le Fonctionnement de cette classe necessite l'import des packetages situés
 * dans la bibliothèque apache.commons.math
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
    private double optimalDistance;
    private double area;
    private Map<Node, Vector2D> pos;
    private Map<Node, Vector2D> disp;

    /**
     * Le constructeur Fruchterman instancie un algorithme de Fruchterman-reingold
     * 
     * @param width       Largeur de la fenêtre (cadre de la visualisation).
     * @param length      Hauteur de la fenêtre (cadre de la visualisation).
     * @param ourGraph    Le Graphe sur lequel, l'algorithme est appliqué.
     * @param iterations  Le nombre d'itérations de l'algorithme.
     * @param temperature La température permettant de stabiliser les noeuds.
     * @requires width != null && length != null.
     * @requires ourGraph != null && iterations > 0 && temperature > 0.
     * @return initialise les noeuds à des positions aléatoires dans un espace 2D.
     */

    public Fruchterman(double width, double length, Graph ourGraph, int iterations, double temperature) {
        this.width = width;
        this.length = length;
        this.nodeSet = new HashSet<>(); // nodeSet est un ensemble contenant tous les noeuds.
        this.edgeSet = new HashSet<>(); // edgeSet est un ensemble contenant toutes les arêtes.
        this.iterations = iterations;
        this.temperature = temperature;
        this.area  = this.width * this.length;
        this.pos = new HashMap<>(); // pos est un tableau associatif qui à chaque noeud correspond sa position x (sur l'abscisse ) et sa position y (sur l'ordonnée).

        this.disp = new HashMap<>(); // disp est egalement un tableau qui à chaque noeud correspond un vecteur de déplacement.

        if (ourGraph.getAllNode() == null || ourGraph.getAllNode().isEmpty()) {
            throw new IllegalStateException("Le graphe ne contient aucun noeud.");
        }

        for (Node node : ourGraph.getAllNode().values()) {
            this.nodeSet.add(node);
        }

        for (Node eachNode : nodeSet) {
            if (eachNode.getEdges() != null) {
                edgeSet.addAll(eachNode.getEdges());
            }
        }
        this.optimalDistance = Math.sqrt(area / Math.abs(this.nodeSet.size()));
        initialisationPosition();
    }

    

    /**
     * initialisationPosition() est une méthode qui permet de positionner aléatoirement les noeuds dans l'espace en empechant les noeuds de depasser les bords de la fenêtre graphique.
     * 
     */
    private void initialisationPosition() {
        System.out.println("***initialisation aléatoire des noeuds.***");
        Random rd = new Random();
        for (Node node : nodeSet) {
            double x = rd.nextDouble() * width ;
            double y = rd.nextDouble() * length;
            pos.put(node, new Vector2D(x, y));
            System.out.println("init noeud : (" +node+ ") à la position ("+pos.get(node)+")");
        }
    }

    /**
     * getWidth est une methode permettant de recupérer la largeur de la fenếtre.
     * @return la largeur de la fenetre.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * setWidth, est une méthode mutatrice qui modifie la largeur de la fenêtre.
     * @param width une variable de type double qui est la nouvelle valeur de la largeur de fenètre.
     */
    public void setWidth(double width) {
        this.width = width;
    }

    /**
     * getLength est une methode permettant de recupérer la hauteur de la fenếtre.
     * @return la hauteur de la fenêtre.
     */
    public double getLength() {
        return this.length;
    }

    /**
     * setLength, est une méthode mutatrice qui modifie la hauteur de la fenêtre.
     * @param length une variable de type double qui est la nouvelle hauteur voulue de la fenetre. 
     */
    public void setLength(double length) {
        this.length = length;
    }

    /**
     * getIterations permet d'obtenir le nombre d'itérations effectués par l'algorithme.
     * @return le nombre d'itérations de l'algorithme
     */
    public int getIterations() {
        return iterations;
    }

    /**
     * est une méthode mutatrice qui modifie le nombre d'iterations de l'algorithme.
     * @param iterations une valeur entière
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
     * attractiveForce() calcule la force attractive entre deux noeuds liés par une arête, ce qui leur permet de se rapprocher.
     * @param distance une variable de type double représentant la distance entre deux noeuds.
     * @requires distance > 0
     * @ensures resultat > 0
     * @return la force attractive entre deux noeuds.
     */
    private double attractiveForce(double distance) {
        return Math.pow(distance, 2) / optimalDistance;
    }

    /**
     * repulsiveForce calcule la force répulsive entre deux noeuds.
     * @param distance de type double, est la distance entre deux noeuds.
     * @requires distance > 0
     * @ensures resultat > 0
     * @return la force repulsive entre deux noeuds.
     */

    private double repulsiveForce(double distance) {
        return Math.pow(optimalDistance, 2) / distance;
    }

    /**
     * divNorm effectue la division d'un vecteur par sa norme, ceci permet davantage de normaliser un vecteur.
     * @param vector     un point ou un vecteur avec des coordonnés x et y
     * @param normVector la norme du vecteur en parametre.
     * @return le produit scalaire entre le vecteur et l'inverse de sa norme.
     */

    private Vector2D divNorm(Vector2D vector, double normVector) {
        return vector.scalarMultiply(1 / normVector);
    }

    /**
     * applicationFruchterman, c'est la methode principale de l'algorithme, c'est elle qui s'occupe d'appliquer les forces.
     */

    public void applicationFruchterman() {

        for (int i = 1; i <= iterations; i++) {
            System.out.println("***********applicationFruchterman numero "+i+"***********");
            System.out.println("***Force de repulsion***");
            for (Node v : nodeSet) {
                disp.put(v, new Vector2D(0, 0));
                for (Node u : nodeSet) {
                    if (u.equals(v) == false) {

                        Vector2D posV = pos.get(v);
                        Vector2D posU = pos.get(u);
                        Vector2D delta = posV.subtract(posU);

                        double normDelta = delta.getNorm();
                        Vector2D deltaDivNormDelta = divNorm(delta, normDelta);


                        System.out.println("***Valeur de Delta entre le noeud "+v+"("+posV+") et le noeud "+u+"("+posU+") = "+delta+"***"); 
                        System.out.println("Valeur de normDelta : " + normDelta);
                        System.out.println("Valeur de deltaDivNormDelta :  "+deltaDivNormDelta);



                        disp.put(v, disp.get(v).add(deltaDivNormDelta.scalarMultiply(repulsiveForce(normDelta))));

                        System.out.println("******deplacement du noeud "+v+ " : "+disp.get(v).add(deltaDivNormDelta.scalarMultiply(repulsiveForce(normDelta)))+"********");

                    }
                }
            }

            for (Edge e : edgeSet) {
                System.out.println("***Force d'attraction***");
                Node v = e.getSourceNode();
                Node u = e.getDestinationNode();

                Vector2D delta = pos.get(v).subtract(pos.get(u));
                double normDelta = delta.getNorm();

                Vector2D deltaDivNormDelta = divNorm(delta, normDelta);

                if (normDelta == 0 || Double.isNaN(normDelta)) {
                    
                    deltaDivNormDelta = new Vector2D(15, 15);
                } else {
                    deltaDivNormDelta = divNorm(delta, normDelta);
                }

                if (Double.isNaN(deltaDivNormDelta.getX()) || Double.isNaN(deltaDivNormDelta.getY())) {
                    System.err.println(" NaN détecté");
                    System.out.println("Delta "+delta+ "norm "+normDelta);
                    System.exit(-1);  
                }


                System.out.println("*************************************");

                System.out.println("***Valeur de Delta entre le noeud "+v+"("+pos.get(v)+") et le noeud "+u+"("+pos.get(u)+") = "+delta+"***"); 
                System.out.println("Valeur de normDelta : " + normDelta);
                System.out.println("Valeur de deltaDivNormDelta :  "+deltaDivNormDelta);

                System.out.println("******************************************");

                Vector2D updateDispV = disp.get(v).subtract(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta)));
                disp.put(v, updateDispV);
                System.out.println("***NOUVEAU DEPLACEMENT DE  "+v+": ("+updateDispV+")****");


                Vector2D updateDispU = disp.get(u).add(deltaDivNormDelta.scalarMultiply(attractiveForce(normDelta)));
                disp.put(u, updateDispU);

                System.out.println("***NOUVEAU DEPLACEMENT DE  "+u+": ("+updateDispU+")****");

                System.out.println("******");
            }

            for (Node v : nodeSet) {

                Vector2D dispV = disp.get(v);
                double normVdisp = dispV.getNorm();
                Vector2D divNormDisp = divNorm(dispV, normVdisp);

                double minimum = Math.min(normVdisp, temperature); 

                pos.put(v, pos.get(v).add(divNormDisp.scalarMultiply(minimum)));

                System.out.println("**********************************");

                System.out.println("**** nouvelle position de "+v+" est : ("+pos.get(v).add(divNormDisp.scalarMultiply(minimum))+")****");

                System.out.println("***************");



                double newX = Math.min(width, Math.max(15, pos.get(v).getX()));  
                double newY = Math.min(length, Math.max(15, pos.get(v).getY()));  


                System.out.println("*****Coordonnes de v avant mise : ("+newX+";"+newY+")*****");
                pos.put(v, new Vector2D(newX, newY));
                System.out.println("****Coordonnes de v apres mise : ("+newX+";"+newY+")*****");

                System.out.println("*******************************");

            }
            temperature *= 0.65;
        }
        System.out.println("****Fin de l'application de l'algorithme****");
    }

}
