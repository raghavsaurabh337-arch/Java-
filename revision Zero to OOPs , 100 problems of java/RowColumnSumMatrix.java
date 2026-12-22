/*  Row-wise and column-wise sums; */
class RowColumnSumMatrix{
	public static void main(String[] args){
		int [][] arr={
			{1,2,8},
			{5,4,3}
		};
		// column-wise
		for(int i=0;i<=arr.length;i++){
			int column=0;
			//int row=0;
			for(int j=0;j<arr.length;j++){
				column+=arr[j][i];
				
				
			}
			System.out.println(" ");
			
			System.out.println("Column "+(i+1)+": "+column);
		}
		
		// row-wise
		for(int i=0;i<arr.length;i++){
			
			int row=0;
			for(int j=0;j<arr[0].length;j++){
				row+=arr[i][j];
				
				
			}
			System.out.println(" ");
			
			System.out.println("row-wise "+(i+1)+": "+row);
		}
		
		
	}

}
