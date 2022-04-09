package algo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import processing.data.JSONArray;
import processing.data.JSONObject;

/**
 * This class provides methods for dealing with input/output for JSON files
 * 
 * @author Luca Castelli Aleardi (INF421, Ecole Polytechnique, dec 2021)
 */
public class IO {
	
	/**
	 * Load an instance of the 'Minimum Partition problem' from an input JSON file
	 * 
	 * @param filename  name of the input file
	 */
	public static Instance loadInputInstance(String filename){
		System.out.print("Reading JSON input file: "+filename+"...");
		JSONObject json;
		
		json = loadFile(filename);
		System.out.println("ok");
		
		String id = json.getString("id");
		int n = json.getInt("n");
		int m = json.getInt("m");
		
		System.out.println("Name of the input instance: "+id);
		
		System.out.print("Reading coordinates...");
		JSONArray xCoord = json.getJSONArray("x");
		JSONArray yCoord = json.getJSONArray("y");
		if(xCoord.size()!=n)
			throw new Error("Error: wrong number of vertex x-coordinates");
		if(yCoord.size()!=n)
			throw new Error("Error: wrong number of vertex y-coordinates");
		
		int[] x=xCoord.getIntArray();
		int[] y=yCoord.getIntArray();
		System.out.println("done");
		
		System.out.print("Reading edges...");
		int[] edge_i = json.getJSONArray("edge_i").getIntArray();
		int[] edge_j = json.getJSONArray("edge_j").getIntArray();
		System.out.println("done (size="+edge_i.length+")");
		
		System.out.println("\tname: "+id);
		System.out.println("\tnumber of vertices: "+n);
		System.out.println("\tnumber of edges: "+m);
		System.out.println("Input instance loaded from file\n------------------");
		
		return new Instance(id, n, m, x, y, edge_i, edge_j);
	}
	
	/**
	 * Check the output format (JSON file) of the solution
	 * 
	 * @param filename  name of the output file
	 */
	public static boolean checkOutputFile(String filename, Instance instance){
		System.out.println("Checking output format (JSON file): "+filename);
		JSONObject json;
		
		json = loadFile(filename);
		
		String id = json.getString("instance");
		if(id==null || id.equals(instance.id)==false)
			throw new Error("Wrong name for the output");		
		System.out.println("\tName of the output instance ("+id+"): ok");
		
		JSONArray colors_field = json.getJSONArray("colors");
		if(colors_field==null)
			throw new Error("Error: missing 'colors' field");
		
		System.out.print("\tChecking colors...");
		int[] colors=colors_field.getIntArray();
		if(colors ==null || colors.length!=instance.m)
			throw new Error("Error: wrong number of colors");
		
		for(int c: colors)
			if(c<0 || c>=instance.m)
				throw new Error("Error: wrong color: "+c);
		
		System.out.println("ok");
		
		return true;
	}

	/**
	 * Load a JSON object from input file
	 * 
	 * @param filename name of the input file
	 */
	private static JSONObject loadFile(String filename) {
		JSONObject outgoing=null;
		BufferedReader reader = null;
		FileReader fr = null;

		try {
			fr = new FileReader(filename);
			reader = new BufferedReader(fr);
			outgoing = new JSONObject(reader);
		} catch (IOException e) {
			System.err.format("IOException: %s%n", e);
		} finally {
			try {
				if (reader != null)
					reader.close();

				if (fr != null)
					fr.close();
			} catch (IOException ex) {
				System.err.format("IOException: %s%n", ex);
			}
		}
		
		return outgoing;
	}

    /**
     * Output the solution to a JSON file
     */		   
    public static void saveSolutionToJSON(Solution solution, String output) {
    	if(output==null)
    		throw new Error("Wrong output file name");
    	if(solution==null)
    		throw new Error("Error: solution not defined");
    	
    	System.out.print("Saving solution to Json file ("+output+")... ");
    	
    	TC.ecritureDansNouveauFichier(output);
    	TC.println("{"); // first line
    	TC.println("\t\"type\": \"Solution_CGSHOP2022\","); 
    	TC.println("\t\"instance\": \""+solution.instance.id+"\","); // write instance name
    	TC.println("\t\"num_colors\": "+solution.numColors+","); // write number of colors
    	
    	TC.print("\t\"colors\": "); // write the colors of the edges
    	TC.print("[");
    	TC.print(solution.colors[0]); // color of the first edge
    	for(int i=1; i<solution.colors.length; i++)
    		TC.print(", "+solution.colors[i]);
    	TC.println("]");
    	
    	// output the width and height
    	TC.println("}");
    	
    	TC.ecritureSortieStandard();
    	System.out.println("done");
    }
	
}
