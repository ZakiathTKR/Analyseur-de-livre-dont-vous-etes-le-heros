package model;

import java.util.*;

/**
 * La classe Graph représente un graphe composé de noeuds et d'arêtes.
 * Elle permet d'ajouter des noeuds et d'établir des relations entre eux via des arêtes.
 * Chaque noeud est associé à un identifiant unique.
 * 
 * @author ilyass boukho
 */
public class Graph {

    /**
     * La collection de tous les noeuds du graphe, où la clé est l'identifiant du noeud
     * et la valeur est l'objet Node correspondant.
     */
    private Map<Integer, Node> allNodes;

    /**
     * Le constructeur crée et initialise un nouveau graphe vide.
     * Il crée une nouvelle collection pour stocker les noeuds.
     */
    public Graph() {
        allNodes = new HashMap<>();
    }

    /**
     * Ajoute un nouveau noeud au graphe.
     * 
     * @param newNode Le noeud à ajouter au graphe.
     * @ensures Le noeud est ajouté à la collection des noeuds du graphe.
     */
    public void addNode(Node newNode) {
        allNodes.put(newNode.getId(), newNode);
    }

    /**
     * Permet d'obtenir tous les noeuds du graphe.
     * 
     * @return Une Map contenant tous les noeuds du graphe, où la clé est l'identifiant du noeud
     *         et la valeur est l'objet Node correspondant.
     */
    public Map<Integer, Node> getAllNode() {
        return allNodes;
    }

    /**
     * Permet de récupérer un noeud spécifique à partir de son identifiant.
     * 
     * @param idOfNode L'identifiant du noeud à récupérer.
     * @return Le noeud correspondant à l'identifiant spécifié, ou null si aucun noeud n'est trouvé.
     */
    public Node getNode(int idOfNode) {
        return allNodes.get(idOfNode);
    }

    /**
     * Permet de supprimer un noeud du graphe en fonction de son identifiant.
     * 
     * @param idOfNode L'identifiant du noeud à supprimer.
     * @ensures Le noeud correspondant à l'identifiant est supprimé du graphe.
     */
    public void removeNode(int idOfNode) {
        allNodes.remove(idOfNode);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de tous les noeuds du graphe.
     * 
     * @return Une chaîne contenant une liste de tous les noeuds sous forme de texte.
     */
    @Override
    public String toString() {
        return allNodes.values().toString();
    }
}
