package Bush;

public class Patterns {

	public static void main(String[] args) {
		
		        int rows = 5; // Total number of rows

		        for (int i = 1; i <= rows; i++) {
		            // Print leading spaces
		            for (int j = i; j < rows; j++) {
		                System.out.print(" ");
		            }

		            // Print stars with a space
		            for (int k = 1; k <= i; k++) {
		                System.out.print("* ");
		            }

		            // Move to next line
		            System.out.println();
		        }
		    }
		}

	
