package vizualisation;

import javax.swing.*;
import java.awt.*;

public class Windows extends JFrame {
    private GraphPanel panel;

    public Windows(Fruchterman frucht) {
        
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int screenWidth = screenSize.width-30;
        int screenHeight = screenSize.height-80;
        
        this.setTitle("analyseur de ldveh");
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