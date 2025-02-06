package graphes;
    /**
     * Une arête représente un lien entre deux nœuds dans un graphe.
     * Elle part d'un nœud source et mène à un nœud de destination.
     * Cette classe permet de modéliser les connexions entre paragraphes.
     * @param sourceNode Identifiant du nœud de départ.
     * @param destinationNode Identifiant du nœud d'arrivée.
     * @author TOUKOUROU Zakiath
     */
 public class Edge {

    private int sourceNode; 
    private int destinationNode; 

    public Edge (int sourceNode, int destinationNode){
        this.sourceNode = sourceNode; 
        this.destinationNode = destinationNode; 
    }

    public int getSource(){
        return this.sourceNode;  
    }

    public int getDestination(){
        return this.destinationNode; 
    }

    @Override
    public String toString(){
        return "Edge to : " + destinationNode;
    }

 }



