package vizualisation;

import java.awt.*;
import java.util.Map;
import java.util.Set;


import javax.swing.JPanel;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import model.*;

public class GraphPanel extends JPanel {
    private Map<Node,Vector2D> positions;
    private Set<Edge> edges;
    public GraphPanel(Map<Node,Vector2D> positions,Set<Edge> edges){
        this.positions = positions;
        this.edges = edges;

    }


    @Override
    public void  paintComponent(Graphics g){
        
        g.setColor(Color.BLACK);
        for(Edge edge : edges){
            Node nodeSource = edge.getSourceNode();
            Node nodeDestination = edge.getDestinationNode();
            Vector2D posSource = positions.get(nodeSource);
            Vector2D posDestination = positions.get(nodeDestination);
            if(posSource != null && posDestination != null){
                g.drawLine((int)posSource.getX(),(int)posSource.getY(),(int)posDestination.getX(), (int)posDestination.getY());
            }
        }                             
        
        for(Map.Entry<Node,Vector2D> entry : positions.entrySet()){
            Vector2D nodePos = entry.getValue();
            g.setColor(Color.RED);
            g.fillOval((int)nodePos.getX() -6 , (int) nodePos.getY()-6 , 20, 20);
            g.setColor(Color.WHITE);
            g.drawString(String.valueOf(entry.getKey().getId()) , (int)nodePos.getX()-6, (int) nodePos.getY()+6);
            
        }
    }
}
