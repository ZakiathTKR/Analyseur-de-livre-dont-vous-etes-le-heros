package vizualisation;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import model.*;
import observers.ListenerModel;
import analysis.AnalyseLdveh;

/**
 * GraphPanel est le panneau graphique sur lequel le graphe est dessiné. 
 */
public class GraphPanel extends JPanel implements ListenerModel, MouseListener, MouseMotionListener, MouseWheelListener {

    private Graph graph;
    private Map<Node, Vector2D> positions; // positions des nœuds composant le graphe.
    private Set<Edge> edges; // ensemble constitué des arêtes du graphe.
    private double zoomScale = 1.0; // échelle initiale pour le zoom avec la souris.
    private double translateX = 0; 
    private double translateY = 0;
    private Point lastMousePosition = null; // Dernière position de la souris utilisée pour calculer le glissement.

    /**
     * Constructeur du panneau graphique.
     * 
     * @param graph Le graphe tirée du livre.
     * @param positions Les positions des nœuds.
     * @param edges L'ensemble des arêtes.
     */
    public GraphPanel(Graph graph, Map<Node, Vector2D> positions, Set<Edge> edges) {
        super();
        this.graph = graph;
        this.positions = positions;
        this.edges = edges;
        this.setBackground(Color.BLACK);
        
        // Ajout des différents écouteurs.
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        this.addMouseWheelListener(this);
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        double delta = e.getPreciseWheelRotation();
        if (delta < 0) {
            this.zoomScale *= 1.1;
        } else {
            this.zoomScale /= 1.1;
        }
        this.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.lastMousePosition = e.getPoint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (this.lastMousePosition != null) {
            Point current = e.getPoint();
            this.translateX += (current.getX() - this.lastMousePosition.getX()) / this.zoomScale;
            this.translateY += (current.getY() - this.lastMousePosition.getY()) / this.zoomScale;
            this.lastMousePosition = current;
            this.repaint();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Point clickPoint = e.getPoint();
        // Inversion des transformations pour obtenir les coordonnées réelles.
        double realX = (clickPoint.getX() - this.translateX) / this.zoomScale;
        double realY = (clickPoint.getY() - this.translateY) / this.zoomScale;

        for (Map.Entry<Node, Vector2D> entry : this.positions.entrySet()) {
            Vector2D pos = entry.getValue();
            double dx = realX - pos.getX();
            double dy = realY - pos.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance <= 10) { // Détection de la tolérance pour le clic.
                Node clickedNode = entry.getKey();
                String title = "Noeud " + clickedNode.getId();
                String content = clickedNode.getText();
                JOptionPane.showMessageDialog(this, content, title, JOptionPane.INFORMATION_MESSAGE);
                break;
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) {
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        setCursor(Cursor.getDefaultCursor());
    }
    
    @Override
    public void mouseMoved(MouseEvent e) { }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.drawGraph((Graphics2D) g);
    }

    /**
     * méthode permettant de dessiner le graphe sur la vue graphique
     *
     * @param g2 Le crayon Graphics2D
     */
    private void drawGraph(Graphics2D g2) {
        g2.translate(this.translateX, this.translateY);
        g2.scale(this.zoomScale, this.zoomScale);
        this.drawEdges(g2);
        this.drawNodes(g2);
    }

    /**
     *méthode permettant de dessiner les aretes du graphe
     *
     * @param g2 Le crayon utilisé pour le dessin.
     */
    private void drawEdges(Graphics2D g2) {
        g2.setColor(Color.GRAY);
        for (Edge edge : this.edges) {
            Vector2D src = this.positions.get(edge.getSourceNode());
            Vector2D dst = this.positions.get(edge.getDestinationNode());
            if (src != null && dst != null) {
                int x1 = (int) src.getX();
                int y1 = (int) src.getY();
                int x2 = (int) dst.getX();
                int y2 = (int) dst.getY();
                g2.drawLine(x1, y1, x2, y2);
            }
        }
    }

    /**
     * méthode permettant de dessiner les aretes du graphe
     *
     * @param g2 Le Graphics2D utilisé pour dessiner.
     */
    private void drawNodes(Graphics2D g2) {
        AnalyseLdveh analyse = new AnalyseLdveh(this.graph);

        List<Integer> fightNodes = analyse.getFightNodes();
        List<Integer> luckyNodes = analyse.getLuckyNodes();
        List<Integer> objectNodes = analyse.getObjectsNode();
        List<Integer> userChoiceNodes = analyse.getChoiceNodes();
        List<Integer> habilityNode = analyse.getHabilityNode();

        
        for (Map.Entry<Node, Vector2D> entry : this.positions.entrySet()) {
            Node node = entry.getKey();
            Vector2D pos = entry.getValue();
            int x = (int) pos.getX();
            int y = (int) pos.getY();

            if (node.getId() == 400 || node.getId() == 1 ) {
                g2.setColor(Color.MAGENTA);
            } else if(luckyNodes.contains(node.getId())){
                g2.setColor(Color.GREEN);
            } else if (habilityNode.contains(node.getId())) {
                g2.setColor(new Color(11,83,69));
            }  
            else if(objectNodes.contains(node.getId())){
                g2.setColor(new Color(118,68,138));
            } else if (userChoiceNodes.contains(node.getId())) {
                g2.setColor(new Color(26,82,118));
            } else if(fightNodes.contains(node.getId())) {
                g2.setColor(Color.ORANGE);
            } else if (node.getEdges().isEmpty()) {
                g2.setColor(Color.RED);
            } else {
                g2.setColor(Color.BLUE);
            }

            g2.fillOval(x - 6, y - 6, 17, 17);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 8));
            g2.drawString(String.valueOf(node.getId()), x - 5, y + 5);
        }
    }
    
    /**
     * Méthode appelée quand le modèle change, et qui redessine le panneau.
     */
    @Override
    public void updateModel() {
        this.repaint();
    }
}
