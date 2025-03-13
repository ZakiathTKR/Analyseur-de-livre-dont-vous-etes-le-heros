package model;
/**
    La classe Edge permet de representer un lien entre un noeud source et un noeud destination
    @author Zakiath TOUKOUROU
 */

public class Edge {
    private Node sourceNode;
    private Node destinationNode;

    /**
         * Le constructeur crée et initialise une nouvelle instance de Edge avec un noeud source et un noeud destination
         * @param sourceNode, le noeud de depart
         * @param destinationNode, le noeud d'arrivee
    */

    public Edge(Node sourceNode, Node destinationNode){
        this.sourceNode = sourceNode;
        this.destinationNode = destinationNode;
    }

    /**
     * getSourceNode() est un getter qui permet d'accéder à l'attribut sourceNode d'un objet Edge
     * @return this.sourceNode, le noeud source
     */
    public Node getSourceNode() {
        return this.sourceNode;
    }

    /**
     * getDestinationNode() est un getter qui permet d'accéder à l'attribut destinationNode d'un objet Edge
     * @return this.destinationNode, le noeud d'arrivee
     */
    public Node getDestinationNode(){

        return this.destinationNode;
    }
    /**
     * setSourceNode() est un setter qui permet de modifier le noeud de départ
     * @param source, nouveau noeud de départ.
     */

    public void setSourceNode(Node source){

        this.sourceNode = source;
    }

    /**
     * setdestinationNode() est un setter qui permet de mettre à jour le noeud d'arrivee
     * @param destination, nouveau noeud d'arrivé.
     */
    public void setDestinationNode(Node destination){
        this.destinationNode = destination;
    }

    @Override
    public String toString(){

        return "" + this.destinationNode;
    }
}
