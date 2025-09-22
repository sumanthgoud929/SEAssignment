import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
Title: Fermat Near Misses
Filename: hw1_fermat_near_misses.java
External files needed: None
External files created: None
Programmers: Sai Teja Mudragada, Sumanth Goud Balasani
Emails: SaiTejaMudragada@lewisu.edu, SumanthGoudBalasan@lewisu.edu
Course: CPSC-60500-001
Course Name: Software Engineering
Date submitted: 
Description:
    This program searches for "near misses" of Fermat’s Last Theorem
    where x^n + y^n ≈ z^n for integers x, y in [10, k] and 2 < n < 12.
Resources used:
    - Fermat’s Last Theorem: https://www.youtube.com/watch?v=ReOQ300AcSU
*/
public class HW1_fermat_near_misses {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Fermat Near Misses");
		System.out.println("Type 'exit' at any prompt to stop the program.\n");

		while (true) {
			// Ask for power n
			System.out.print("Enter an integer value for n (where 2 < n < 12): ");
			String nInput = br.readLine();
			if (nInput.equalsIgnoreCase("exit"))
				break;

			System.out.print("Enter a maximum value for x and y (k > 10): ");
			String kInput = br.readLine();
			if (kInput.equalsIgnoreCase("exit"))
				break;

			int n, k;
			try {
				n = Integer.parseInt(nInput);
				k = Integer.parseInt(kInput);
			} catch (NumberFormatException e) {
				System.out.println("Please enter valid integer values for n and k.\n");
				continue;
			}

			// Validate input
			if (n <= 2 || n >= 12 || k <= 10) {
				System.out.println("Invalid input. Please follow the constraints.\n");
				continue;
			}

			double smallestRelMiss = 1.0; // Start with worst case
			int bestX = 0, bestY = 0, bestZ = 0;
			long bestMiss = 0;

			// Loop through all x and y values
			for (int x = 10; x <= k; x++) {
				for (int y = 10; y <= k; y++) {
					// lhs = x^n + y^n
					double lhs = Math.pow(x, n) + Math.pow(y, n);

					// Estimate z as the nth root of lhs
					int z = (int) Math.pow(lhs, 1.0 / n);
					double zPower = Math.pow(z, n);
					double z1Power = Math.pow(z + 1, n);

					// Calculate misses
					double miss1 = Math.abs(lhs - zPower);
					double miss2 = Math.abs(z1Power - lhs);
					double miss = Math.min(miss1, miss2);

					double relMiss = miss / lhs;

					// Check if this is the best result so far
					if (relMiss < smallestRelMiss) {
						smallestRelMiss = relMiss;
						bestX = x;
						bestY = y;
						bestZ = z;
						bestMiss = (long) miss;

						// Print new best result
						System.out.println("\nNew smallest relative miss found:");
						System.out.println("x = " + bestX + ", y = " + bestY + ", z = " + bestZ);
						System.out.println("Miss = " + bestMiss);
						System.out.printf("Relative Miss = %.7f%n", smallestRelMiss);
						System.out.println("----------------------------------------");
					}
				}
			}

			// Final result after completing search
			System.out.println("\nSearch complete.");
			if (bestX != 0 && bestY != 0) {
				System.out.println("Smallest relative miss:");
				System.out.println("x = " + bestX + ", y = " + bestY + ", z = " + bestZ);
				System.out.println("Miss = " + bestMiss);
				System.out.printf("Relative diff = %.7f%n", smallestRelMiss);
			} else {
				System.out.println("No valid results found.");
			}

			System.out.println("\n==================================================\n");
		}

		br.close();
	}
}
