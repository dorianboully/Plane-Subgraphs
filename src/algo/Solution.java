package algo;

import jdg.graph.*;

/**
 * A class defining a solution to the Minimum Partition problem. <br>
 * 
 * The parallel-motion steps of all robots are stored in an ArrayList<byte[]>,
 * whose 'k-th' element is an array of size 'n'.<br>
 * 
 * @author Luca Castelli Aleardi (INF421, Ecole Polytechnique, dec 2021)
 *
 */
public class Solution {
	/** Instance of the graph for which the solution is calculated */
	public Instance instance;

	/**
	 * number of sub-graphs in the partition or, equivalently the number of colors
	 * (size of the solution)
	 */
	public int numColors;

	/** array storing the colors of edges */
	public int[] colors;

	/**
	 * Initialize the solution <br>
	 * trivial partition (only one color): all edges belong to the same sub-graph
	 */
	public Solution(Instance instance, int m) {
		this.instance = instance;
		this.numColors = 1;
		this.colors = new int[m];
	}

	/**
	 * Initialize the solution <br>
	 */
	public Solution(Instance instance, int numColors, int[] colors) {
		this.instance = instance;
		this.numColors = numColors;
		this.colors = colors;
	}

	/**
	 * Check whether the solution describes a valid partition into plane sub-graphs.
	 * 
	 * @return TRUE if the sub-graphs are PLANE (no edge crossings)
	 */
	public boolean isValid() {
		int m = instance.m;
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < i; j++) {
				if (colors[i] == colors[j] && instance.cross(i, j)) {
					return false;
				}
			}
		}
		return true;
	}

	public String toString() {
		String result = "Solution to the input instance: " + this.instance.id + "\n";
		result = result + "\tnumber of sub-graphs (number of colors): " + this.numColors + "\n";
		return result;
	}
	
	public void print() {
		System.out.println(this.toString());
		this.instance.print();
		System.out.println("Array of the colors used for each edge");
		print(this.colors);
	}
	
	private void print(int[] t) {
    	System.out.print("[");
    	for(int x: t)
    		System.out.print(x+" ");
    	System.out.println("]");
    }

}
