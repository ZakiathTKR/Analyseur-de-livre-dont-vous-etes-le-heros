package graphes;
import java.util.*;
public class Node {
    /*  id : le numero du paragraphe
        description : le contenu du texte
    */
    private  int id;
    private String description;
    private List<Edge> edges;

    public Node (int id, String description){
        this.id = id;
        this.description = description;
        this.edges = new ArrayList<>();
    }

    public int getId(){
        return this.id;
    }

    public String getDescription(){
        return this.description;
    }

    public List<Edge> getEdges() {
        return this.edges;
    }

    public void addEdge(Edge edge){
        this.edges.add(edge);
    }

    @Override
    public String toString(){
        return "Noeud : " + this.id + ":" + this.description;
    }
 }
