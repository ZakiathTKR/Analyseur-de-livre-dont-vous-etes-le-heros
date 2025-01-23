package affichagegraphe;
import java.util.HashMap; 
import java.util.Map;
public class Node {
    /*  id : le numero du paragraphe
        text : le contenu du texte
        connexions : lien vers le noeud suivant
        idCible : numéro du paragraphe destinataire
        description : contenu texte du paragraphe destinataire
    */

    private  int id;
    private String text;
    private Map<Integer,String> connexions;

    public Node (int id, String text){
        this.id = id;
        this.text = text;
        this.connexions = new HashMap<>();
    }

    public int getId(){
        return this.id;
    }

    public String getText(){
        return this.text;
    }

     public Map<Integer,String> getConnexions(){
        return connexions;
    }

    public void addConnexions(int targetId, String description){
        connexions.put(targetId, description);
    }

    @Override
    public String toString(){
        return "Paragraphe : " + id + ":" + text + "\nChoix: " + connexions ;
    }
 }