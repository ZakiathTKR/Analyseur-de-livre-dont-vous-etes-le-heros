package vizualisation;

import java.awt.*;
import java.util.Map;
import java.util.Set;

import javax.swing.JPanel;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import model.*;
import observations.ListenerModel;

public class GraphPanel extends JPanel implements ListenerModel {
    private Map<Node,Vector2D> positions;
    private Set<Edge> edges;
    public GraphPanel(Map<Node,Vector2D> positions,Set<Edge> edges){
        this.positions = positions;
        this.edges = edges;

    }


    @Override
    public void  paintComponent(Graphics g){
        super.paintComponent(g);
        
        // dessin des arêtes
        g.setColor(Color.GRAY);
        for(Edge edge : edges){
            Node nodeSource = edge.getSourceNode();
            Node nodeDestination = edge.getDestinationNode();
            Vector2D posSource = positions.get(nodeSource);
            Vector2D posDestination = positions.get(nodeDestination);
            if(posSource != null && posDestination != null){
                g.drawLine((int)posSource.getX(),(int)posSource.getY(),(int)posDestination.getX(), (int)posDestination.getY());
            }
        }                             
        
        // dessin des noeuds.
        for(Map.Entry<Node,Vector2D> entry : positions.entrySet()){
            Vector2D nodePos = entry.getValue();
            g.setColor(Color.BLUE);
            g.fillOval((int)nodePos.getX() -6 , (int) nodePos.getY()-6 , 17, 17);
            g.setColor(Color.WHITE);
            g.setFont(new Font(TOOL_TIP_TEXT_KEY, ALLBITS, 8));
            g.drawString(String.valueOf(entry.getKey().getId()) , (int)nodePos.getX()-5, (int) nodePos.getY()+5);
            
        }
    }

    @Override 
    public void updateModel(){
        repaint();
    }
}
