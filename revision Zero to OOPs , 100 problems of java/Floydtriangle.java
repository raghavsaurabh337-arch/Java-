/* Floyd's triangle */
import java.util.*;
class Floydtriangle{
	public static void main(String[] ags){
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the values ;");
		int number=sc.nextInt();
			int count=0;
		for(int i=0;i<number;i++){
		
			for(int j=0;j<i;j++){
				count++;
				System.out.print(count+" ");
			}
			System.out.println("   ");
		}
	}

}