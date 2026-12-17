/*  Find duplicates and the frequency of each element */

class DuplicatesAndFrequency{
	public static void main(String[] ars){
		int duplicates;
		int count=0;
		int arr[]={3,4,2,3,5,7,8,9,4,3};
		for(int i=0;i<arr.length-1;i++){
			boolean found=false;
			for(int j=i+1;j<arr.length-1;j++){
				if(arr[i]==arr[j]){
					found=true;
					
					   
				}
			}
				if(!found){
					System.out.print(arr[i]+"  ");
				}
			
		}
		
	
	}
}