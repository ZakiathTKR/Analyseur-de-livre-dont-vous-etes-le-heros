package vizualisation;

import javax.swing.*;
import java.awt.*;

/**
 * Classe représentant le panneau de légende.
 */
public class LegendPanel extends JPanel {

    public LegendPanel() {
        this.setLayout(new FlowLayout(FlowLayout.CENTER));
        this.setBackground(Color.WHITE);
        
        this.add(createLegendItem(Color.ORANGE, "Noeud de Combat"));
        this.add(createLegendItem(Color.GREEN, "Noeud de Test de Chance"));
        this.add(createLegendItem(new Color(11,83,69), "Noeud de Test d'Habilité"));
        this.add(createLegendItem(new Color(118,68,138), "Noeud contenant des objets"));
        this.add(createLegendItem(new Color(26,82,118), "Noeud de Choix de Direction"));
        this.add(createLegendItem(Color.MAGENTA, "Noeud de Debut et de Fin"));
        this.add(createLegendItem(Color.RED, "Noeud de Defaite"));
        this.add(createLegendItem(Color.BLUE, "Noeud Standard"));
    }

    private JPanel createLegendItem(Color color, String label) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel colorBox = new JLabel();
        colorBox.setOpaque(true);
        colorBox.setBackground(color);
        colorBox.setPreferredSize(new Dimension(20, 20));

        JLabel text = new JLabel(" " + label);
        panel.add(colorBox);
        panel.add(text);
        panel.setOpaque(false);
        return panel;
    }
}
