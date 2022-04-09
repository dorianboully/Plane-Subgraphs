package algo;

import java.util.ArrayList;
import java.util.LinkedList;
import Jama.Matrix;

/**
 * A class defining an instance of the problem containing: <br>
 * -) the coordinates of vertices <br>
 * -) the list of ordered edges of the input graph <br>
 * 
 * @author Luca Castelli Aleardi (INF421, Ecole Polytechnique, dec 2021)
 *
 */
public class Instance {
    /** coordinates of the bounding box containing all vertices*/
    public int xmin=Integer.MAX_VALUE, xmax=Integer.MIN_VALUE, ymin=Integer.MAX_VALUE, ymax=Integer.MIN_VALUE;
    
    /** number of vertices */
    int n;
    /** number of edges */
    int m;
    /** Name of the input instance */
    String id;
    /** array storing the x-coordinates of the vertices */
    int[] x;
    /** array storing the y-coordinates of the vertices */
    int[] y;
    /** arrays storing the edges (the two extremities): <br>
     * -) edges_i[k] stores the index of the first vertex of the k-th edge <br>
     * -) edges_j[k] stores the index of the second vertex of the k-th edge
     **/
    int[] edge_i, edge_j;
        
    public Instance(String name, int n, int m, int[] x, int[] y, int[] edge_i, int[] edge_j) {
    	if(x==null || y==null || x.length!=n || y.length!=n)
    		throw new Error("Error: vertex coordinates are not defined or wrong");
    	if(edge_i==null || edge_i.length!=m)
       		throw new Error("Error: edges are not defined or wrong: m="+m+", edge_i size="+edge_i.length);

    	if(edge_j==null || edge_j.length!=m)
    		throw new Error("Error: edges are not defined or wrong: m="+m+", edge_j size="+edge_j.length);
    	
    	this.id=name;
    	this.n=n;
    	this.m=m;
    	this.x=x;
    	this.y=y;
    	this.edge_i=edge_i;
    	this.edge_j=edge_j;
    	
    	this.computeBoundingBox();
    }
    
    /**
     * Compute and store the bounding box containing all vertices. <br>
     * Results are stored in the 'xmin/xmax/ymin/ymax' fields of this class.
     */
    public void computeBoundingBox() {
    	for(int i=0;i<n;i++) {
    		xmin=Math.min(xmin, x[i]);
    		xmax=Math.max(xmax, x[i]);
    		ymin=Math.min(ymin, y[i]);
    		ymax=Math.max(ymax, y[i]);
    	}
    }
    
    public String toString() {
    	String result="Instance of Minimum Partition problem:\n";
    	result=result+"\tnumber of vertices="+this.n+"\n";
    	result=result+"\tnumber of edges="+this.m+"\n";
    	result=result+"\tbounding box= ["+this.xmin+", "+this.xmax+"]x["+this.ymin+", "+this.ymax+"]\n";
    	
    	return result;
    }
    
    
    public void print() {
    	System.out.println("vertex coordinates: ");
    	this.print(x);
    	this.print(y);
    	System.out.println("edges: ");
    	this.print(edge_i);
    	this.print(edge_j);
    }

    private void print(int[] t) {
    	System.out.print("[");
    	for(int x: t)
    		System.out.print(x+" ");
    	System.out.println("]");
    }
    
    
    public boolean cross(int a, int b) {
    	/**
    	 * Returns true if and only if the edges indexed by 'a' and 'b' in the instance are crossing
    	 */
        double[][] I = new double[2][2];
        double[][] J = new double[2][2];
        I[0][0] = x[this.edge_i[a]];
        I[1][0] = y[this.edge_i[a]];
        I[0][1] = -x[this.edge_i[b]];
        I[1][1] = -y[this.edge_i[b]];
        J[0][0] = x[this.edge_j[a]];
        J[1][0] = y[this.edge_j[a]];
        J[0][1] = -x[this.edge_j[b]];
        J[1][1] = -y[this.edge_j[b]];
        Matrix A = new Matrix(J);
        A.minusEquals(new Matrix(I));
        
        double[][] vals = {{x[this.edge_i[b]]-x[this.edge_i[a]]},{y[this.edge_i[b]]-y[this.edge_i[a]]}};
        
        Matrix B = new Matrix(vals);
        
        try {
        	Matrix T = A.solve(B);
        	// System.out.println(T.get(0, 0)+","+T.get(1, 0));
        	return (T.get(0, 0) > 0 && T.get(0, 0) < 1) && ((T.get(1, 0) > 0 && T.get(1, 0) < 1));
        }
        catch (RuntimeException e) {
        	System.out.println("Singular Matrix");
        	return false;
        }
      }
    
    public DualGraph computeDual() {
        ArrayList<Integer>[] adj = new ArrayList[m];
        for (int i=0; i<m; ++i) {
            adj[i] = new ArrayList<Integer>();
            for (int j=0; j<i; j++) {
                if (cross(i, j)) {
                    adj[i].add(j);
                }
            }
        }
        DualGraph G = new DualGraph(m, adj, 1);
        return G;
    }

    public DualGraph computeDualDsatur() {
        ArrayList<Integer>[] adj = new ArrayList[m];
        for (int i=0; i<m; ++i) {
            adj[i] = new ArrayList<Integer>();
            for (int j=0; j<i; j++) {
                if (cross(i, j)) {
                    adj[i].add(j);
                    adj[j].add(i);
                }
            }
        }
        DualGraph G = new DualGraph(m, adj);
        return G;
    }
}
