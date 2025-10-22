package Bush;

public class NumericPattern {

	public static void main(String[] args) {
		for (int i = 5; i >= 1; i--) {         // row loop
            for (int j = 5; j >= i; j--) { // column loop
                System.out.print(j + " ");
            }
            System.out.println();
		}

	}

}
