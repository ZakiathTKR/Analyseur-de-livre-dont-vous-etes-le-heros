package model;

import java.util.ArrayList;
import java.util.List;

 /**
     * La classe Node permet de representer un paragraphe de notre livre
     * @author Zakiath TOUKOUROU
*/

public class Node {
    private int id;
    private String text;
    private List<Edge> edges;
    
    /** 
     * Le constructeur initialise un noeud avec un identifiant et un texte
     * @param id , un entier representant l'identifiant du paragraphe
     * @param text, un string representant, le texte contenu dans le paragraphe
     * @param edges, qui est une liste de lien vers d'autre paragraphe
    */

    public Node(int id, String text){
        this.id = id;
        this.text = text;
        this.edges = new ArrayList<>();
    }

    /**
     * @return getId() retourne l'identifiant d'un paragraphe (noeud).
     */

    public int getId(){
        return this.id;
    }

    /**
     * @return getText() retourne le texte contenu dans un paragraphe (noeud).
     */

    public String getText() {
        return text;
    }

    /**
     * @param id, nouvel identifiant du paragraphe.
     */

    public void setId(int id){
        this.id = id;
    }

    /**
     * @param text, nouveau texte du paragraphe.
     */

    public void setText (String text){
        this.text = text;
    }

    /**
     * @param newEdge, nouvelle arête à ajouter.
     */

    public void addEdge(Edge newEdge){
        this.edges.add(newEdge);
    }

    /**
     * @return getEdges() retourne la liste des arêtes du noeud.
     */

    public List<Edge> getEdges(){
        return this.edges;
    }

    @Override
    public String toString(){
        return  ""+this.id ;
    }


}
