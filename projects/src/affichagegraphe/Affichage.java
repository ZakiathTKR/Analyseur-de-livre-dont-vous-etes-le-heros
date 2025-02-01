package affichagegraphe;

public class Affichage {
    public static void main(String[] args) {
        Parser parser = new Parser();
        parser.parse("/home/gle241/Documents/unicaen/l2Info/conceptionLogicielle/analyseur-de-ldveh/projects/books/df-06-le-labyrinthe-de-la-mort.txt");
        System.out.println(parser.toString());

        //Graph graph = parser.getGraph();
        // Manipuler ou analyser le graph comme souhaité
    }
}


