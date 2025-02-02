package graphes;
    // une arete est un lien partant d'un noeud de depart et allant vers un noeud d'arrivée. 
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
        return "Edge : " + sourceNode + " vers " + destinationNode;
    }

 }



