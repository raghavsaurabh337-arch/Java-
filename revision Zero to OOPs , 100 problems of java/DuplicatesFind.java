/* Find duplicates */

class DuplicatesFind{
	public static void main(String[] rgs){
		int[] arr={23,4,5,2,6,3,4,8,6,9,7,8,4};
		for(int i=1;i<arr.length;i++){
			int duplicates=0;
			boolean find=false;
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]==arr[j]){
					
					find=true;
				}
			}
			if(!find){
				System.out.print(arr[i]+"  ");
			}
			
		}
	}
}