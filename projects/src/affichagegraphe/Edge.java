package affichagegraphe;
    // une arete est un lien partant d'un noeud de depart et allant vers un noeud d'arrivée. 
 public class Edge extends Node{

    private Node sourceNode; 
    private Node destinationNode; 

    public Edge (Node sourceNode, Node destinationNode){
        this.sourceNode = sourceNode; 
        this.destinationNode = destiantionNode; 
    }

    public int getSource(){
        return this.sourceNode;  
    }

    public int getDestination(){
        return this.destinationNode; 
    }


 }



