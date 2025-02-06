package graphes;
import java.util.*;
public class Node {
   /**
     * La classe Node représente un paragraphe dans un livre.
     * Chaque nœud est identifié par un numéro unique et contient une description.
     * @param id représente le numéro d'un paragraphe.
     * @param description est le contenu textuel d'un paragraphe.
     * @param edges est la liste des liens(arêtes) vers d'autres pargraphes.
     * @author TOUKOUROU Zakiath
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
