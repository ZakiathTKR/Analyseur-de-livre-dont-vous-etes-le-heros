package unitTests;

import model.Edge;
import model.Node;

public class EdgeTest {
    public static void main(String[] args) {
        
        System.out.println("Exécution des tests pour Edge...");
        
        // Création des nœuds de test
        Node noeudSource = new Node(1, "Nœud Source");
        Node noeudDestination = new Node(2, "Nœud Destination");
        
        // Test du constructeur
        Edge edge = new Edge(noeudSource, noeudDestination);
        System.out.println("Test du constructeur: " + 
            (edge.getSourceNode() == noeudSource && edge.getDestinationNode() == noeudDestination ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getSourceNode
        boolean testGetSourceNode = edge.getSourceNode() == noeudSource;
        System.out.println("Test getSourceNode: " + (testGetSourceNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getDestinationNode
        boolean testGetDestinationNode = edge.getDestinationNode() == noeudDestination;
        System.out.println("Test getDestinationNode: " + (testGetDestinationNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setSourceNode
        Node nouveauNoeudSource = new Node(3, "Nouvelle Source");
        edge.setSourceNode(nouveauNoeudSource);
        boolean testSetSourceNode = edge.getSourceNode() == nouveauNoeudSource;
        System.out.println("Test setSourceNode: " + (testSetSourceNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setDestinationNode
        Node nouveauNoeudDestination = new Node(4, "Nouvelle Destination");
        edge.setDestinationNode(nouveauNoeudDestination);
        boolean testSetDestinationNode = edge.getDestinationNode() == nouveauNoeudDestination;
        System.out.println("Test setDestinationNode: " + (testSetDestinationNode ? "RÉUSSI" : "ÉCHOUÉ"));
        
 
        
      
        System.out.println("\nTests Edge terminés.");
    }
}
