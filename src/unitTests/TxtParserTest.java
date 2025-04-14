package unitTests;

import model.Edge;
import model.Graph;
import model.Node;
import parser.TxtParser;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class TxtParserTest {
    public static void main(String[] args) {
        try {
          
            System.out.println("Exécution des tests pour TxtParser...");
            
            // Création d'un fichier de test temporaire
            File fichierTest = File.createTempFile("test", ".txt");
            fichierTest.deleteOnExit();
            
            // Écriture du contenu d'exemple dans le fichier de test
            try (FileWriter writer = new FileWriter(fichierTest)) {
                writer.write("1\n");
                writer.write("Ceci est le premier paragraphe.\n");
                writer.write("Rendez-vous au 2\n\n");
                writer.write("2\n");
                writer.write("Ceci est le deuxième paragraphe.\n");
                writer.write("Rendez-vous au 3\n");
                writer.write("Rendez-vous au 1\n\n");
                writer.write("3\n");
                writer.write("Ceci est le troisième paragraphe.\n");
                writer.write("Rendez-vous au 1\n");
            }
            
            TxtParser parser = new TxtParser(fichierTest.getAbsolutePath());
            
            // Test de getRegexNode
            boolean testGetRegexNode = "^\\d+$".equals(parser.getRegexNode());
            System.out.println("Test getRegexNode: " + (testGetRegexNode ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Test de getRegexEdge
            boolean testGetRegexEdge = "Rendez-vous au\\s+(\\d+)".equals(parser.getRegexEdge());
            System.out.println("Test getRegexEdge: " + (testGetRegexEdge ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Test de setRegexNode
            String nouvelleRegexNoeud = "^[0-9]+$";
            parser.setRegexNode(nouvelleRegexNoeud);
            boolean testSetRegexNode = nouvelleRegexNoeud.equals(parser.getRegexNode());
            System.out.println("Test setRegexNode: " + (testSetRegexNode ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Test de setRegexEdge
            String nouvelleRegexArete = "Allez à\\s+(\\d+)";
            parser.setRegexEdge(nouvelleRegexArete);
            boolean testSetRegexEdge = nouvelleRegexArete.equals(parser.getRegexEdge());
            System.out.println("Test setRegexEdge: " + (testSetRegexEdge ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Réinitialisation des expressions régulières pour le test d'analyse
            parser.setRegexNode("^\\d+$");
            parser.setRegexEdge("Rendez-vous au\\s+(\\d+)");
            
            // Test de parse
            Graph graphe = parser.parse();
            
            // Vérifier si tous les nœuds sont créés
            Map<Integer, Node> noeuds = graphe.getAllNode();
            boolean testNoeudsCreees = noeuds.size() == 3 && 
                                      noeuds.containsKey(1) && 
                                      noeuds.containsKey(2) && 
                                      noeuds.containsKey(3);
            
            System.out.println("Test de création des nœuds: " + (testNoeudsCreees ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Vérifier si les nœuds ont le contenu correct
            Node noeud1 = noeuds.get(1);
            Node noeud2 = noeuds.get(2);
            Node noeud3 = noeuds.get(3);
            
            boolean testContenuNoeuds = noeud1.getId() == 1 && 
                                     noeud2.getId() == 2 && 
                                     noeud3.getId() == 3 && 
                                     noeud1.getText().contains("Ceci est le premier paragraphe.") && 
                                     noeud2.getText().contains("Ceci est le deuxième paragraphe.") && 
                                     noeud3.getText().contains("Ceci est le troisième paragraphe.");
            
            System.out.println("Test du contenu des nœuds: " + (testContenuNoeuds ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Vérifier si les arêtes sont correctement créées
            boolean testNombreAretes = noeud1.getEdges().size() == 1 && 
                                   noeud2.getEdges().size() == 2 && 
                                   noeud3.getEdges().size() == 1;
            
            System.out.println("Test du nombre d'arêtes: " + (testNombreAretes ? "RÉUSSI" : "ÉCHOUÉ"));
            
            // Vérifier si les arêtes pointent vers les bons nœuds
            boolean testArete1 = noeud1.getEdges().get(0).getDestinationNode() == noeud2;
            System.out.println("Test de l'arête 1: " + (testArete1 ? "RÉUSSI" : "ÉCHOUÉ"));
            
            boolean aAreteVersNoeud1 = false;
            boolean aAreteVersNoeud3 = false;
            
            for (Edge arete : noeud2.getEdges()) {
                if (arete.getDestinationNode().getId() == 1) aAreteVersNoeud1 = true;
                if (arete.getDestinationNode().getId() == 3) aAreteVersNoeud3 = true;
            }
            
            System.out.println("Test de l'arête 2 vers le nœud 1: " + (aAreteVersNoeud1 ? "RÉUSSI" : "ÉCHOUÉ"));
            System.out.println("Test de l'arête 2 vers le nœud 3: " + (aAreteVersNoeud3 ? "RÉUSSI" : "ÉCHOUÉ"));
            
            boolean testArete3 = noeud3.getEdges().get(0).getDestinationNode() == noeud1;
            System.out.println("Test de l'arête 3: " + (testArete3 ? "RÉUSSI" : "ÉCHOUÉ"));
            
            
            System.out.println("\nTests TxtParser terminés.");
            
        } catch (IOException e) {
            System.out.println("Erreur dans les tests: " + e.getMessage());
        }
    }
}
