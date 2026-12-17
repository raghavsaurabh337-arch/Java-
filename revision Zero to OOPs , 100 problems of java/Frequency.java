/* the frequency of each element*/
class Frequency{
	public static void main(String[] args){
		int []arr={3,4,2,5,6,7,3,4,8,9,4};
	
		for(int i=0;i<arr.length;i++){
				int count=0;
			for(int j=0;j<arr.length;j++){
				if(arr[i]==arr[j]){
					count++;
					
				}
			
			
		}
		System.out.println("frequency : "+arr[i]+" "+count);
		
	}
	}
	
}