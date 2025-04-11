package vizualisation;

import javax.swing.*;
import java.awt.*;

/**
 * Classe représentant la fenêtre JFrame.
 */
public class Windows extends JFrame {
    private GraphPanel graphPanel;
    private LegendPanel legendPanel;

    /**
     * Constructeur de la fenêtre graphique.
     * @param frucht L'algorithme de Fruchterman.
     */
    public Windows(Fruchterman frucht) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        
        this.setTitle("ANALYSEUR DE LDVEH");
        this.setSize(screenWidth, screenHeight);
        this.setBackground(Color.BLACK);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        legendPanel = new LegendPanel();
        legendPanel.setPreferredSize(new Dimension(screenWidth, 70));
        legendPanel.setBackground(Color.GRAY);
        

        this.graphPanel = new GraphPanel(frucht.getGraph(), frucht.getPos(), frucht.getEdgeSet());
        this.add(legendPanel, BorderLayout.NORTH);  
        this.add(graphPanel, BorderLayout.CENTER); 

        frucht.addListener(graphPanel);

        this.setVisible(true);
    }
}
