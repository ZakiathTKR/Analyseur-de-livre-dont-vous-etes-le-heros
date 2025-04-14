package unitTests;

import model.Edge;
import model.Node;
import java.util.List;

public class NodeTest {
    public static void main(String[] args) {
        
        System.out.println("Exécution des tests pour Node...");
        
        // Test du constructeur
        Node noeud = new Node(1, "Texte du paragraphe de test");
        boolean testConstructeur = noeud.getId() == 1 && 
                                 "Texte du paragraphe de test".equals(noeud.getText()) && 
                                 noeud.getEdges().isEmpty();
        System.out.println("Test du constructeur: " + (testConstructeur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getId
        boolean testGetId = noeud.getId() == 1;
        System.out.println("Test getId: " + (testGetId ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getText
        boolean testGetText = "Texte du paragraphe de test".equals(noeud.getText());
        System.out.println("Test getText: " + (testGetText ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setId
        noeud.setId(5);
        boolean testSetId = noeud.getId() == 5;
        System.out.println("Test setId: " + (testSetId ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setText
        noeud.setText("Texte mis à jour");
        boolean testSetText = "Texte mis à jour".equals(noeud.getText());
        System.out.println("Test setText: " + (testSetText ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de addEdge
        Node noeudDestination = new Node(2, "Texte destination");
        Edge arete = new Edge(noeud, noeudDestination);
        noeud.addEdge(arete);
        
        List<Edge> aretes = noeud.getEdges();
        boolean testAddEdge = aretes.size() == 1 && aretes.get(0) == arete;
        System.out.println("Test addEdge: " + (testAddEdge ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getEdges
        noeud = new Node(1, "Texte du paragraphe de test");
        boolean testAretesVides = noeud.getEdges().isEmpty();
        
        Node noeudDestination1 = new Node(2, "Destination 1");
        Node noeudDestination2 = new Node(3, "Destination 2");
        
        Edge arete1 = new Edge(noeud, noeudDestination1);
        Edge arete2 = new Edge(noeud, noeudDestination2);
        
        noeud.addEdge(arete1);
        noeud.addEdge(arete2);
        
        aretes = noeud.getEdges();
        boolean testGetEdges = aretes.size() == 2 && 
                              aretes.contains(arete1) && 
                              aretes.contains(arete2);
        
        System.out.println("Test getEdges vide: " + (testAretesVides ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test getEdges avec éléments: " + (testGetEdges ? "RÉUSSI" : "ÉCHOUÉ"));
        
    
        
       
        System.out.println("\nTests Node terminés.");
    }
}
