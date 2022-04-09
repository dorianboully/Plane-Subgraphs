package algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class DualGraph {
    /**
     * Class representing the "dual graph" of the input, whose vertices are the
     * edges of the input, and such that to vertices are connected if and only if
     * the corresponding edges cross in the input.
     */
    public int n; // Number of vertices of the dual
    public LinkedList<Integer>[] adj; // Adjacency List representing the dual
    public int numColors = 1; // Number of colors used in the solution

    // Constructor
    public DualGraph(int n, LinkedList<Integer>[] adj, int numColors){
        this.n = n;
        this.adj = adj;
        this.numColors = numColors;
    }
	
    public String toString() {
        String result = "Dual Graph";
        result += "\nNumber of vertices :"+this.n+"\n";
        result += toString(adj);
        return result;
    }

    public String toString(LinkedList<Integer>[] adj) {
        String result = "Adjacency list :\n{";
        for (int i=0; i<n; i++) {
            result += "\n\tv("+i+") : "+toString(adj[i]);
        }
        result += "\n}";
        return result;
    }
	
    public String toString(LinkedList<Integer> l) {
        String result = "[ ";
        Iterator<Integer> it = l.iterator();
        while (it.hasNext())
            {
                int i = it.next();
                result += i+" ";
            }
        result += "]";
        return result;
    }

    public int[] greedyColoring() {
        int[] colors = new int[n];
		 
        // Initialize all vertices as unassigned
        Arrays.fill(colors, -1);
 
        // Assign the first color to first vertex
        colors[0]  = 0;
 
        // A temporary array to store the available colors. False
        // value of available[cr] would mean that the color cr is
        // assigned to one of its adjacent vertices
        boolean available[] = new boolean[n];
         
        // Initially, all colors are available
        Arrays.fill(available, true);
 
        // Assign colors to remaining V-1 vertices
        for (int u = 1; u < n; u++)
            {
                // Process all adjacent vertices and flag their colors
                // as unavailable
                Iterator<Integer> it = adj[u].iterator() ;
                while (it.hasNext())
                    {
                        int i = it.next();
                        if (colors[i] != -1)
                            available[colors[i]] = false;
                    }
 
                // Find the first available color
                int cr;
                for (cr = 0; cr < n; cr++){
                    if (available[cr])
                        break;
                }
 
                colors[u] = cr; // Assign the found color
                if (1 + cr > this.numColors) {
                    this.numColors = 1 + cr;
                }
 
                // Reset the values back to true for the next iteration
                Arrays.fill(available, true);
            }
        return colors;
    }

    public int[] dsaturColoring() {
        /* Returns an array that represents a
        coloration of the graph using the DSATUR algorithm */
        int num_colored = 0;
        int colors[] = new int[n];
        while (num_colored < n){
            int v = findVertex();
            assignColor(v);
            updateDsat(v);
            num_colored++;
        }
        return null;
    }

    private void updateDsat(int v) {
        // TODO Auto-generated method stub
		
    }

    private void assignColor(int v) {
        // TODO Auto-generated method stub
		
    }

    private int findVertex() {
        // TODO Auto-generated method stub
        return 0;
    }


}
