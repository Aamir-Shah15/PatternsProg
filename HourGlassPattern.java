package Bush;

public class HourGlassPattern {

	 public static void main(String[] args) {
				// Upper inverted pyramid
				for (int i = 1; i <= 5; i++) {
					for (int j = 2; j <= i; j++) {
						System.out.print(" ");
					}
					for (int j = 1; j <= 11 - (2 * i); j++) {
						System.out.print("*");
					}
					System.out.println();
				}
				
				// Lower pyramid
				for (int i = 2; i <= 5; i++) {
					for (int j = 4; j >= i; j--) {
						System.out.print(" ");
					}
					for (int j = 1; j <= (2 * i) - 1; j++) {
						System.out.print("*");
					}
					System.out.println();
				}
			}
		}