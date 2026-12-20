/*n Rotate an array by k positions (left and right)
*/
import java.util.*;
class RotateArrayPositions{
	public static void main(String[] args){
		int [] arr={10,20,30,40,50};
		int positions=2;
		int number=90;
		arr[positions]=number;
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
	}

}