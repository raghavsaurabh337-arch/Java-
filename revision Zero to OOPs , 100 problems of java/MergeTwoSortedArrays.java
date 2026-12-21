/* Merge two sorted arrays	*/

class MergeTwoSortedArrays{
	public static void main(String[] args){
		int [] firstarr={3,4,6,7,9,2};
		int[] secondarr={4,8,5,3,2,3,2};
		
		int []thirdarr=new int[firstarr.length+secondarr.length];
		for(int i=0;i<firstarr.length;i++){
			thirdarr[i]=firstarr[i];
		}
		for(int i=0;i<secondarr.length;i++){
			thirdarr[i + firstarr.length] = secondarr[i];
		}
		for(int i=0; i<thirdarr.length; i++){
		System.out.print(+thirdarr[i] + " ");
		}
			/*System.out.println("Duplicate Remove  ");
		
		for(int i=0;i<thirdarr.length;i++){
			boolean sameElements=false;
			for(int j=i+1;j<thirdarr.length;j++){
				if(thirdarr[i]==thirdarr[j]){
					sameElements=true;
				}
			}
			if(!sameElements){
			System.out.print(" "+thirdarr[i]);
		}
		
		}*/
		System.out.println("Sort Array : ");

for(int i=0; i<thirdarr.length-1; i++){
    for(int j=i+1; j<thirdarr.length; j++){

        if(thirdarr[i] > thirdarr[j]){

            int temp = thirdarr[i];
            thirdarr[i] = thirdarr[j];
            thirdarr[j] = temp;

        }
    }
}

for(int i=0; i<thirdarr.length; i++){
    System.out.println(thirdarr[i]);
}

		
		
		
		
		
		
	}
}