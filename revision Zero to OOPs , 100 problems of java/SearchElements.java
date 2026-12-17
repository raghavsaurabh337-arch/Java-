/* Linear search and binary search	*/

class SearchElements{
	public static void main(String[] args)
	{
		
		// linear search
		int arr[]={2,6,3,4,1,5,7,8,9};
		boolean found=false;
		int searchElements=6;
		for(int i=0;i<arr.length;i++){
			if(arr[i]==searchElements){
				
				System.out.println("lement found at index: "+i);
				found=true;
				break;
			}
			
			
		}
		if(!found){
			System.out.println("not found elements");
		}
		
		
		
		// binary search
		int right=arr.length-1;
		int left=0;
		
		for(int i=0;i<arr.length-1;i++){
		for(int j=0;j<arr.length-1-i;j++){
			if(arr[j]>arr[j+1]){
			int temp = arr[j];
			arr[j] = arr[j+1];
			arr[j+1] = temp;	
			}
		}
		
		}
		
		System.out.println("Sort Array :");
		for(int p=0;p<arr.length;p++){
		System.out.print( arr[p]+"  ");	
			
		}
		while(left<=right){
			int mid;
		mid=(left+right)/2;
		
		if(arr[mid]==searchElements){
			System.out.println("Element found at index: " + mid);
			found=true;
			break;
		}
		else if(searchElements>arr[mid]){
			left=mid+1;
		}
		else{
			right=mid-1;
		}
			}
			if(!found){
			System.out.println("not found elements");
		}
	}
}