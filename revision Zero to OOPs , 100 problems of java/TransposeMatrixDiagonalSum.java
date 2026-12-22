/*  Transpose of a matrix; diagonal sum	*/

class TransposeMatrixDiagonalSum{
	public static void main(String [] args){
		int[][] arr={{5,4,3},{0,6,7}};
		int sum=0;
		for(int i=0;i<arr[0].length;i++){
			
			for(int j=0;j<arr.length;j++){
				
				System.out.print(arr[j][i]+" ");
				if(i==j){
					sum=sum+arr[i][i];
					
				}
			}
			System.out.println(" ");
					
		}
		System.out.print("Sum   "+sum);

	}
}