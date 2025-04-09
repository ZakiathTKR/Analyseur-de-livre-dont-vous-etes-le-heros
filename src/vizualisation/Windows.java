package vizualisation;

import javax.swing.*;
import java.awt.*;


/**
 * Classe representant la fenêtre Jframe
 */
public class Windows extends JFrame {
    private GraphPanel panel;

    /**
     * Constructeur de la fenêtre graphique
     * @param frucht, l'algoithme de fruchterman
     */
    public Windows(Fruchterman frucht) {
        
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        
        this.setTitle("Analyseur de Livre Dont Vous êtes le Heros");
        this.setSize(screenWidth, screenHeight);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.panel = new GraphPanel(frucht.getPos(), frucht.getEdgeSet());
        this.add(panel);
        this.getContentPane().add(panel);
        frucht.addListener(panel);

        this.setVisible(true);
    }

}