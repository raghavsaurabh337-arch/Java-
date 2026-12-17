/*  Sort an array 	*/
import java.util.*;
class SortArray{
public static void main(String[] args){
int [] arr={34,2,1,4,5,6,8,56};
int arraysort=arr[0];
	for(int i=0;i<arr.length-1;i++){
		for(int j=0;j<arr.length-1-i;j++){
			if(arr[j]>arr[j+1]){
			int temp = arr[j];
			arr[j] = arr[j+1];
			arr[j+1] = temp;	
			}
		}
		
		
	}
	 // Printing sorted array
        System.out.print("Sorted Array: ");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
}
}