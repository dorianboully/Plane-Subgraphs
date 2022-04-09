package algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class DualGraph {
    /**
     * Class representing the "dual graph" of the input, whose vertices are the
     * edges of the input, and such that to vertices are connected if and only if
     * the corresponding edges cross in the input.
     */
    public int n; // Number of vertices of the dual
    public ArrayList<Integer>[] adj; // Adjacency List representing the dual
    public int numColors; // Number of colors used in the solution
    public int colors[]; // Array containing the color of each vertex.
    public int dsat[]; // Array containing the saturation degree of each vertex.
    public int deg[]; // Array containing the degree of each vertex.

    // Constructor
    public DualGraph(int n, ArrayList<Integer>[] adj, int numColors){
        this.n = n;
        this.adj = adj;
        this.numColors = numColors;
    }

    public DualGraph(int n, ArrayList<Integer>[] adj) {
        this.n = n;
        this.adj = adj;
        this.numColors = 1;
        this.colors = new int[n];
        this.dsat = new int[n];
        this.deg = new int[n];
        for (int i = 0; i < n; i++) {
            this.colors[i] = -1;
            this.dsat[i] = 0;
            this.deg[i] = adj[i].size();
        }
    }

    public DualGraph(int n) {
        this.n = n;
    }

    public String toString() {
        String result = "Dual Graph";
        result += "\nNumber of vertices :"+this.n+"\n";
        result += toString(adj);
        return result;
    }

    public String toString(ArrayList<Integer>[] adj) {
        String result = "Adjacency list :\n{";
        for (int i=0; i<n; i++) {
            result += "\n\tv("+i+") : "+toString(adj[i]);
        }
        result += "\n}";
        return result;
    }

    public String toString(ArrayList<Integer> l) {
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
        /**
         * Returns an array that represents a
         * coloration of the graph using the DSATUR algorithm.
         */
        for (int i = 0; i < n; i++) {
            int v = findVertex();
            assignColor(v);
            updateDsat(v);
        }
        return colors;
    }

    private void updateDsat(int v) {
        Iterator<Integer> it_v = adj[v].iterator();
        while (it_v.hasNext()) {
            int w = it_v.next();
            if (colors[w] == -1) {
                if (dsat[w] == 0) {
                    dsat[w]++;
                } else {
                    Iterator<Integer> it_w = adj[w].iterator();
                    boolean v_color_is_new = true;
                    // Check if the color assigned to v is equal to the color of one of w's neighbours.
                    while (it_w.hasNext() & v_color_is_new) {
                        int u = it_w.next();
                        if (u != v & colors[u] == colors[v]) {
                            v_color_is_new = false;
                        }
                    }
                    if (v_color_is_new) {
                        dsat[w]++;
                    }
                }
            }
        }
    }

    private void assignColor(int v) {
        boolean free_color[] = new boolean[n];
        Arrays.fill(free_color, true);
        Iterator<Integer> it_v = adj[v].iterator();
        // Gather what colors are free to use for v.
        while (it_v.hasNext()) {
            int w = it_v.next();
            int c = colors[w];
            if (c != -1) {
            	free_color[c] = false;
            }
            
        }
        // Assign the lowest free color to v.
        int i = 0;
        boolean i_is_not_free = true;
        while (i < n & i_is_not_free) {
            if (free_color[i]) {
                i_is_not_free = false;
            } else {
                i++;
            }
        }
        colors[v] = i;
        if (i + 1 > numColors) {
            numColors++;
        }
    }

    private int findVertex() {
        int best_candidate = 0;
        // Find the first vertex not colored.
        while (colors[best_candidate] != -1) {
            best_candidate++;
        }
        int new_candidate = best_candidate + 1;
        // Find an uncolored vertex that maximises (dsat, deg) for the lexical order.
        while (new_candidate < n) {
            if (colors[new_candidate] == -1 & !LexOrderGeq(best_candidate, new_candidate)) {
                best_candidate = new_candidate;
            }
            new_candidate++;
        }
        return best_candidate;
    }

    private boolean LexOrderGeq(int v, int w) {
        return (colors[v] > colors[w] || (colors[v] == colors[w] & deg[v] >= deg[w]));
    }

}
