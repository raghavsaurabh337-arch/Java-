/*  Find the largest, smallest and second largest element */
class LargestSmallest{
	public static void main(String[] args){
		int arr[]={23,10,200,45,28,5000,6,3789,90};
		int largest=0;
		int smallest=arr[0];
		for(int i=0;i<arr.length;i++){
			if(largest<arr[i] ){
				largest=arr[i];
				
			}
			if(smallest>arr[i]){
				smallest=arr[i];
			}
			
		}
		System.out.println("largest number:  "+largest);
		
		
		
		System.out.println("smallest number:  "+smallest);
		
	}
}