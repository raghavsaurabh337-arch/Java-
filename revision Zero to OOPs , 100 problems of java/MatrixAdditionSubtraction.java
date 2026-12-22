/* Matrix addition and subtraction*/
class MatrixAdditionSubtraction{
	public static void main(String[] aegs){
		  int [][]arr={{3,4,2,5},{6,7,8,9}};
		  int [][]arr1={{31,4,2,5},{6,7,8,19}};
		  int [][]addition=new int[2][4];
		  for(int i=0;i<arr.length;i++){
			  for(int j=0;j<arr[i].length;j++){
				  System.out.print(arr[i][j]+"  ");
			  }
			  System.out.println(" ");
		  }
		  
		  
		System.out.println("Second matrix");  
        for(int i=0; i<arr1.length; i++) {
            for(int j=0; j<arr1[i].length; j++) {
                System.out.print(arr1[i][j] + "  ");
            }
            System.out.println();
        }
		  
		  
		  
		System.out.println("\nAddition matrix"); 

		for(int i=0;i<addition.length;i++){
			for(int j=0;j<addition[i].length;j++)
			{
				addition[i][j]=arr[i][j]+arr1[i][j];
				System.out.print(addition[i][j]+"  ");
			}
			System.out.println(" ");
		}	  
		System.out.println("\nsubtraction matrix"); 

		for(int i=0;i<addition.length;i++){
			for(int j=0;j<addition[i].length;j++)
			{
				addition[i][j]=arr[i][j]-arr1[i][j];
				System.out.print(addition[i][j]+"  ");
			}
			System.out.println(" ");
		}	
	}
}