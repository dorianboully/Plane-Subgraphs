package algo;

import java.time.*;

/**
 * Main program for running the algorithm that optimize the Minimum plane
 * partition problem
 * 
 * @author Luca Castelli Aleardi (Ecole Polytechnique, dec 2021)
 */
public class Optimize {

	public static void main(String[] args) {
		Clock c = Clock.systemDefaultZone();
		int p = args.length;
		for (int i = 0; i < p; i++) {
			Instant i1 = c.instant();
			if (args.length < 1) {
				System.out.println("Error: one argument required: input file in JSON format");
				System.exit(0);
			}

			/** name of the input file storing the instance of the problem */
			String inputFile = args[i];
			/** input instance */
			Instance instance = null;
			/** An algorithm for computing a Minimum Partition into plane sub-graphs */
			MyBestAlgorithm algo = null;
			/** Solution of the input problem */
			Solution sol = null;

			if (inputFile.endsWith(".json") == true) {
				instance = IO.loadInputInstance(inputFile); // read the input Json file
				System.out.println(instance);
			} else {
				System.out.println("Error: wrong input format");
				System.out.println("Supported input format: JSON format");
				System.exit(0);
			}

			algo = new MyBestAlgorithm(instance); // define here your best algorithm
			Instant i2 = c.instant();
			Duration d1 = Duration.between(i1, i2);
			System.out.println("Temps de lecture de l'input json et création de l'instance : " + d1.getSeconds() + "s");
			sol = algo.run(); // run the algorithm and compute a solution
			Instant i3 = c.instant();
			Duration d2 = Duration.between(i2, i3);
			System.out.println("Temps total d'execution de l'algorithme (run) : " + d2.getSeconds() + "s");
			boolean check = sol.isValid(); // check whether the solution is valid
			Instant i4 = c.instant();
			Duration d3 = Duration.between(i3, i4);
			System.out.println("Temps de vérification de la solution : " + d3.getSeconds() + "s");
			System.out.println(sol.toString());
			if (check == false)
				throw new Error("Error: the solution is not valid");
			String outputname = "output_" + sol.instance.id + ".json";
			IO.saveSolutionToJSON(sol, outputname); // export the solution to JSON format
			IO.checkOutputFile(outputname, instance); // check the output format
			Instant i5 = c.instant();
			Duration d4 = Duration.between(i4, i5);
			System.out.println("Temps de création de l'output json : " + d4.getSeconds() + "s");
			System.out.println("This is the solution :");
		}
	}

}
