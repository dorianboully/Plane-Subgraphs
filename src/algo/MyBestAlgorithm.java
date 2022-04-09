package algo;

import jdg.graph.*;
import java.time.*;

/**
 * An algorithm minimizing the number of plane sub-graphs. <br>
 * 
 * @author Luca Castelli Aleardi (Ecole Polytechnique, dec 2021)
 *
 */
public class MyBestAlgorithm {
	/** instance of the input problem */
	public Instance instance;

	/** Initialize the algorithm */
	public MyBestAlgorithm(Instance instance) {
		this.instance=instance;
	}
	
	/**
	 * Return a solution Minimizing the number of plane sub-graphs
	 */
	public Solution run() {
		Clock c = Clock.systemDefaultZone();
		Instant i2 = c.instant();
		DualGraph G = instance.computeDual();
		Instant i3 = c.instant();
		Duration d2 = Duration.between(i2, i3);
		System.out.println("Temps de création du dual : "+d2.getSeconds()+"s");
	    int[] colors = G.greedyColoring();
	    Instant i4 = c.instant();
	    Duration d3 = Duration.between(i3, i4);
	    System.out.println("Temps de coloration : "+d3.getSeconds()+"s");
	    Solution sol = new Solution(instance, G.numColors, colors);
	    Instant i5 = c.instant();
	    Duration d4 = Duration.between(i4, i5);
	    System.out.println("Temps de création de la solution : "+d4.getSeconds()+"s");
	    return sol;
	}
	
	public static void main(String[] args) {
	}

}
