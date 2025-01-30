package affichagegraphe;
    // une arete est un lien partant d'un noeud de depart et allant vers un noeud d'arrivée. 
 public class Edge {

    private Node sourceNode; 
    private Node destinationNode; 

    public Edge (Node sourceNode, Node destinationNode){
        this.sourceNode = sourceNode; 
        this.destinationNode = destinationNode; 
    }

    public Node getSource(){
        return this.sourceNode;  
    }

    public Node getDestination(){
        return this.destinationNode; 
    }

    @Override
    public String toString(){
        return "Edge : " + sourceNode.getId() + "," + destinationNode.getId();
    }

 }



