package forcealgorithm;

import java.util.*;

/**
 * this class implements Fruchterman-Rinnegold algorithm 
 * this algorithm calculates the position of each nodes
 * by applying repulsives forces between nodes and attractives forces between edges.
 * @param width, is the width of the frame
 * @param length, is the lenght of the frame
 * @param iterations, is the argument that represents the iterations numbers of our algorithm
 * 
 * @author Bright Gle and ilyass Boukho
 */
public class Fruchterman{

    private double width; 
    private double length; 
    private int iterations;

    public Fruchterman (double width, double length, int iterations){
        this.width = width;
        this.length = length;
        this.iterations = iterations;
    }


}