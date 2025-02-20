package vizualisation;

/**
 * This class implements the Fruchterman-Rinnegold algorithm.
 * This algorithm calculates the position of each node
 * by applying repulsive forces between nodes and attractive forces between edges.
 * The width parameter is the width of the frame.
 * The length parameter is the length of the frame.
 * The iterations parameter represents the number of iterations of the algorithm.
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