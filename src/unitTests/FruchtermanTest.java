package unitTests;

import model.Edge;
import model.Graph;
import model.Node;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import vizualisation.Fruchterman;

import java.util.HashMap;
import java.util.Map;

public class FruchtermanTest {
    public static void main(String[] args) {
        
        System.out.println("Exécution des tests pour Fruchterman...");
        
        
        Graph graphe = new Graph();
        
        Node noeud1 = new Node(1, "Nœud 1");
        Node noeud2 = new Node(2, "Nœud 2");
        Node noeud3 = new Node(3, "Nœud 3");
        Node noeud4 = new Node(4, "Nœud 4");
        
        graphe.addNode(noeud1);
        graphe.addNode(noeud2);
        graphe.addNode(noeud3);
        graphe.addNode(noeud4);
        
        Edge arete1 = new Edge(noeud1, noeud2);
        Edge arete2 = new Edge(noeud2, noeud3);
        Edge arete3 = new Edge(noeud3, noeud4);
        Edge arete4 = new Edge(noeud4, noeud1);
        
        noeud1.addEdge(arete1);
        noeud2.addEdge(arete2);
        noeud3.addEdge(arete3);
        noeud4.addEdge(arete4);
        
        final double LARGEUR = 500.0;
        final double HAUTEUR = 500.0;
        final int ITERATIONS = 10;
        final double TEMPERATURE = 100.0;
        
        Fruchterman fruchterman = new Fruchterman(LARGEUR, HAUTEUR, graphe, ITERATIONS, TEMPERATURE);
        
        // Test du constructeur
        boolean testLargeur = Math.abs(fruchterman.getWidth() - LARGEUR) < 0.001;
        boolean testHauteur = Math.abs(fruchterman.getheight() - HAUTEUR) < 0.001;
        boolean testIterations = fruchterman.getIterations() == ITERATIONS;
        boolean testTemperature = Math.abs(fruchterman.getTemperature() - TEMPERATURE) < 0.001;
        
        System.out.println("Test Largeur: " + (testLargeur ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test Hauteur: " + (testHauteur ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test Itérations: " + (testIterations ? "RÉUSSI" : "ÉCHOUÉ"));
        System.out.println("Test Température: " + (testTemperature ? "RÉUSSI" : "ÉCHOUÉ"));
        
        //test qui vérifie que la position des noeuds sont bien initialisé
        Map<Node, Vector2D> positions = fruchterman.getPos();
        boolean testPositions = positions.size() == 4;
        System.out.println("Test Initialisation des Positions: " + (testPositions ? "RÉUSSI" : "ÉCHOUÉ"));
        
        
        //test Vérifiant que l'ensemble des arêtes est correctement initialisé
        boolean testEnsembleAretes = fruchterman.getEdgeSet().size() == 4;
        System.out.println("Test de l'Ensemble des Arêtes: " + (testEnsembleAretes ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getWidth
        boolean testGetLargeur = Math.abs(fruchterman.getWidth() - LARGEUR) < 0.001;
        System.out.println("Test getWidth: " + (testGetLargeur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setWidth
        double nouvelleLargeur = 800.0;
        fruchterman.setWidth(nouvelleLargeur);
        boolean testSetLargeur = Math.abs(fruchterman.getWidth() - nouvelleLargeur) < 0.001;
        System.out.println("Test setWidth: " + (testSetLargeur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getHeight
        boolean testGetHauteur = Math.abs(fruchterman.getheight() - HAUTEUR) < 0.001;
        System.out.println("Test getHeight: " + (testGetHauteur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setHeight
        double nouvelleHauteur = 800.0;
        fruchterman.setheight(nouvelleHauteur);
        boolean testSetHauteur = Math.abs(fruchterman.getheight() - nouvelleHauteur) < 0.001;
        System.out.println("Test setHeight: " + (testSetHauteur ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getIterations
        boolean testGetIterations = fruchterman.getIterations() == ITERATIONS;
        System.out.println("Test getIterations: " + (testGetIterations ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de setIterations
        int nouvellesIterations = 20;
        fruchterman.setIterations(nouvellesIterations);
        boolean testSetIterations = fruchterman.getIterations() == nouvellesIterations;
        System.out.println("Test setIterations: " + (testSetIterations ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getTemperature
        boolean testGetTemperature = Math.abs(fruchterman.getTemperature() - TEMPERATURE) < 0.001;
        System.out.println("Test getTemperature: " + (testGetTemperature ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getPos
        boolean testGetPos = fruchterman.getPos() != null && fruchterman.getPos().size() == 4;
        System.out.println("Test getPos: " + (testGetPos ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de getEdgeSet
        boolean testGetEdgeSet = fruchterman.getEdgeSet().size() == 4;
        System.out.println("Test getEdgeSet: " + (testGetEdgeSet ? "RÉUSSI" : "ÉCHOUÉ"));
        
        // Test de applicationFruchterman
        Map<Node, Vector2D> positionsOriginales = new HashMap<>();
        for (Map.Entry<Node, Vector2D> entry : fruchterman.getPos().entrySet()) {
            positionsOriginales.put(entry.getKey(), new Vector2D(entry.getValue().getX(), entry.getValue().getY()));
        }
        
        // Appliquer l'algorithme de Fruchterman-Reingold
        fruchterman.applicationFruchterman();
        
        boolean positionsChangees = false;
        for (Map.Entry<Node, Vector2D> entry : fruchterman.getPos().entrySet()) {
            Node noeud = entry.getKey();
            Vector2D nouvellePosition = entry.getValue();
            Vector2D positionOriginale = positionsOriginales.get(noeud);
            
            if (Math.abs(nouvellePosition.getX() - positionOriginale.getX()) > 0.001 || 
                Math.abs(nouvellePosition.getY() - positionOriginale.getY()) > 0.001) {
                positionsChangees = true;
                break;
            }
        }
        
        System.out.println("Test des Changements de Positions: " + (positionsChangees ? "RÉUSSI" : "ÉCHOUÉ"));
        
        
        
        System.out.println("\nTests Fruchterman terminés.");
    }
}
