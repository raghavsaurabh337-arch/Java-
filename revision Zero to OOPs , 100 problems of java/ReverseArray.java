/* 23. Reverse an array in place
*/

class ReverseArray{
public static void main(String[] ags){
	int []arr={2,5,7,2,9,4,7};
	int start=0;
	int end=arr.length-1;
		for(int i=1;i<=arr.length;i++){
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
	
			
		}
		for(int j=0;j<arr.length;j++){
			System.out.print(arr[j]+" ");
		}
}
}