package affichagegraphe;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Parser {
    private Graph graph;
    private Map<Integer,String> teste;

    public Parser() {
        this.graph = new Graph();
        this.teste = new HashMap<>();  
         }

    public void parse(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int id = 0;
            String currentText = "";
            int currentNumber = 0;
            Node currentNode;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.matches("\\d+")) { 
                    teste.put(currentNumber,currentText);
                    currentNumber = Integer.parseInt(line);
                    currentText = "";
                     // Vérifie si la ligne est un numéro de section
                    currentNode = new Node(id, line);
                    graph.addNode(currentNode);
                } else{
                    currentText += line;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Map<Integer,String> getTest(){return teste;}
    public Graph getGraph() {
        return graph;
    }

    public String toString(){
        String s = "";

    for (Map.Entry<Integer, String> entry : teste.entrySet()) {
    int key = entry.getKey();
    String value = entry.getValue();

    s += "[" + key + "] : " + value + "\n";

      }

      return s;
    }
}
