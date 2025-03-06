package vizualisation;

import java.awt.*;

import javax.swing.*;

public class Windows extends JFrame {
    private GraphPanel panel;

    public Windows(Fruchterman frucht) {

        this.setTitle("analyseur de ldveh");
        this.setSize(1100, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.panel = new GraphPanel(frucht.getPos(), frucht.getEdgeSet());
        this.add(panel);
        this.getContentPane().add(panel);
        this.setBackground(Color.BLUE);

        this.setVisible(true);
    }

}