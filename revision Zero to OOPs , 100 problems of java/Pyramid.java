
/*  Pyramid and inverted pyramid*/
import java.util.*;

class Pyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the lenght od start;");
		int number = sc.nextInt();
		System.out.println("pyramid  ");

		for (int i = 1; i <= number; i++) {
			for (int j = number; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print("* ");
			}

			System.out.println(" ");
		}
		
		// inverted pyramid 
			System.out.println("inverted pyramid  ");
		for(int i=1;i<=number;i++){
			for(int j=1;j<=i;j++){
				System.out.print("  ");
			}
			for(int k=number;k>=i;k--){
				System.out.print(" *");
			}
			System.out.println(" ");
			
		}

	}

}