package Bush;

public class InvertedTrianglePattern {

	public static void main(String[] args) {
       
		 int n = 6; // height of the triangle

	        for (int i = n; i >= 1; i--) {
	            // spaces ke liye j
	            for (int j = 1; j <= n - i; j++) {
	                System.out.print(" ");
	            }
	            // stars ke liye k
	            for (int k = 1; k <= 2 * i - 1; k++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }

	}

}
