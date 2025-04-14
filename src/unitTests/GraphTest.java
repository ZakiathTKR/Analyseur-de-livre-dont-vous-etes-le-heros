package unitTests;

import model.Graph;
import model.Node;
import java.util.Map;

public class GraphTest {
    public static void main(String[] args) {
        
        System.out.println("Exécution des tests pour Graph...");
        
        // Test du constructeur
        Graph graphe = new Graph();
        boolean testConstructeur = graphe.getAllNode().isEmpty();
        System.out.println("Test du constructeur: " + (testConstructeur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de addNode
        Node noeud1 = new Node(1, "Texte du nœud 1");
        Node noeud2 = new Node(2, "Texte du nœud 2");
        
        graphe.addNode(noeud1);
        boolean testAddNode1 = graphe.getAllNode().size() == 1;
        
        graphe.addNode(noeud2);
        boolean testAddNode2 = graphe.getAllNode().size() == 2 && 
                              graphe.getAllNode().containsKey(1) && 
                              graphe.getAllNode().containsKey(2) &&
                              graphe.getAllNode().get(1) == noeud1 &&
                              graphe.getAllNode().get(2) == noeud2;
        
        System.out.println("Test addNode 1: " + (testAddNode1 ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test addNode 2: " + (testAddNode2 ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getAllNode
        graphe = new Graph();
        boolean testGetAllNodeVide = graphe.getAllNode().isEmpty();
        
        graphe.addNode(noeud1);
        graphe.addNode(noeud2);
        
        Map<Integer, Node> tousLesNoeuds = graphe.getAllNode();
        boolean testGetAllNode = tousLesNoeuds.size() == 2 && 
                                tousLesNoeuds.get(1) == noeud1 && 
                                tousLesNoeuds.get(2) == noeud2;
        
        System.out.println("Test getAllNode vide: " + (testGetAllNodeVide ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test getAllNode avec éléments: " + (testGetAllNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getNode
        boolean testGetNode = graphe.getNode(1) == noeud1 && 
                             graphe.getNode(2) == noeud2 && 
                             graphe.getNode(3) == null;
        
        System.out.println("Test getNode: " + (testGetNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de removeNode
        graphe.removeNode(1);
        boolean testRemoveNode1 = graphe.getAllNode().size() == 1 && 
                                 graphe.getNode(1) == null && 
                                 graphe.getNode(2) == noeud2;
        
        graphe.removeNode(2);
        boolean testRemoveNode2 = graphe.getAllNode().size() == 0;
        
        System.out.println("Test removeNode 1: " + (testRemoveNode1 ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test removeNode 2: " + (testRemoveNode2 ? "RÉUSSI" : "ÉCHOUÉ"));
        
       
        
        
        System.out.println("\nTests Graph terminés.");
    }
}
