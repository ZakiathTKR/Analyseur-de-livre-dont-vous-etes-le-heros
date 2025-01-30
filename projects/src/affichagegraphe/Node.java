package affichagegraphe;
public class Node {
    /*  id : le numero du paragraphe
        description : le contenu du texte
    */
    private  int id;
    private String description;

    public Node (int id, String description){
        this.id = id;
        this.description = description;
    }

    public int getId(){
        return this.id;
    }

    public String getDescription(){
        return this.description;
    }

    @Override
    public String toString(){
        return "Noeud : " + this.id + ":" + this.description;
    }
 }
