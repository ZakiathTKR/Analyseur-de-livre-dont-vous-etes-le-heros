package graphes;

import model.Node;

import java.util.HashMap;
import java.util.Map;

public class Graph {
    /**
     * Un Graph, represente l'ensemble des noeuds du livre
     * son role est de stocker tous les noeuds du livre
     * on aura besoin d'une collection de map, pour stocker chaque noeud, representé par son id et son contenu
     * la hashmap contiendra, un integer, qui nous permettra d'acceder directement a un noeud specifique
     * @param allnodes, represente tous les noeuds de la collection
     */

    private Map<Integer, Node> allNodes;

    /**
     * lorsqu'on appelle le constructeur, il nous construit un graphe, i.e chaque noeud est rassemblé dans un tableau
     * associatif
     */
    public Graph(){
        allNodes = new HashMap<>();
    }

    /**
     * dans le livre, on peut ajouter des noeuds, obtenir un noeud specifique, ou tous les noeuds
     */

    public void addNode(Node newNode){
        /**
         * addNode permet d'ajouter a la collection de noeud existant, un nouveau noeud
         */
        allNodes.put(newNode.getId(), newNode);
    }

    public Map<Integer, Node> getAllNode(){
        /**
         * getAllNode nous permets d'obtenir tous les noeuds de la collection
         */
        return allNodes;
    }

    public Node getNode(int idOfNode){
        /**
         * getNode permet de recuperer un noeud specifique a partir de son id
         */
        return allNodes.get(idOfNode);
    }
}
