package Bush;

public class HollowPryamid {

	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++ ) {
            // space print
            for (int j = 5; j >= i; j--) {
                System.out.print(" ");
            }
            // star print
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
		}

	}

}
