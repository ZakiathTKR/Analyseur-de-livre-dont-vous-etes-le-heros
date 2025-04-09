package vizualisation;

import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import java.util.Set;
import javax.swing.*;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import model.*;
import observers.ListenerModel;

/**
 * GraphPanel est le panneau graphique sur lequel le graphe est dessiné. 
 */
public class GraphPanel extends JPanel implements ListenerModel, MouseListener, MouseMotionListener, MouseWheelListener {

    private Map<Node, Vector2D> positions; // positions des noeuds composant le graphe.
    private Set<Edge> edges; // ensemble constitués des aretes du graphe.
    private double zoomScale = 1.0; // echelle initiale pour le zoom avec la souris.
    private double translateX = 0; 
    private double translateY = 0;
    private Point lastMousePosition = null; // Dernière position de la souris utilisée pour calculer le glissement.

    /**
     * Constructeur du panneau graphique
     *
     * @param positions Les positions des nœuds.
     * @param edges L'ensemble des arêtes.
     */
    public GraphPanel(Map<Node, Vector2D> positions, Set<Edge> edges) {
        super();
        this.positions = positions;
        this.edges = edges;
        
        // ajout des differents ecouteurs.
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        this.addMouseWheelListener(this);
    }

    /**
     * Gère le zoom avec la molette de la souris ou avec la palette tactile.
     * @param e L'événement de la molette.
     */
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

    /**
     * Stocke la position de la souris lors du clic.
     * @param e L'événement de clic.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        this.lastMousePosition = e.getPoint();
    }

    /**
     * Gère le déplacement en recalculant les décalages en fonction du déplacement de la souris.
     *
     * @param e L'événement de déplacement.
     */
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

    /**
     * methode permettant d'afficher le contenu d'un noeud, lorsqu'un clique est effectué sur celui ci.
     *
     * @param e L'événement de clic.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        Point clickPoint = e.getPoint();
        //inversions des transformations pour l'obtention des coordonnées réelles
        double realX = (clickPoint.getX() - this.translateX) / this.zoomScale;
        double realY = (clickPoint.getY() - this.translateY) / this.zoomScale;

        for (Map.Entry<Node, Vector2D> entry : this.positions.entrySet()) {
            Vector2D pos = entry.getValue();
            double dx = realX - pos.getX();
            double dy = realY - pos.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            // detection de la tolerance pour le clic
            if (distance <= 10) { 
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
    
    /**
     * methode qui change le curseur fleche en main quand la souris entre dans le composant.
     *
     * @param e L'événement d'entrée de la souris.
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
    
    /**
     * méthode qui établit le curseur par défaut quand la souris sort du composant.
     *
     * @param e L'événement de sortie de la souris.
     */
    @Override
    public void mouseExited(MouseEvent e) {
        setCursor(Cursor.getDefaultCursor());
    }
    
    @Override
    public void mouseMoved(MouseEvent e) { }

    /**
     * Redessine le composant en appelant la méthode drawGraph.
     *
     * @param g L'objet Graphics utilisé pour dessiner.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.drawGraph((Graphics2D) g);
    }

    /**
     * Applique les transformations de translation et de zoom, puis dessine les arêtes et les nœuds.
     *
     * @param g2 Le Graphics2D utilisé pour dessiner.
     */
    private void drawGraph(Graphics2D g2) {
        g2.translate(this.translateX, this.translateY);
        g2.scale(this.zoomScale, this.zoomScale);
        this.drawEdges(g2);
        this.drawNodes(g2);
    }

    /**
     * methode permettant de dessiner toutes les arêtes du graphe.
     *
     * @param g2 Le Graphics2D utilisé pour le dessin.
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
     *  methode permettant de dessiner les nœuds du graphe
     *
     * @param g2 Le Graphics2D utilisé pour dessiner.
     */
    private void drawNodes(Graphics2D g2) {
        for (Map.Entry<Node, Vector2D> entry : this.positions.entrySet()) {
            Node node = entry.getKey();
            Vector2D pos = entry.getValue();
            int x = (int) pos.getX();
            int y = (int) pos.getY();

            if (node.getId() == 400) {
                g2.setColor(Color.GREEN);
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
