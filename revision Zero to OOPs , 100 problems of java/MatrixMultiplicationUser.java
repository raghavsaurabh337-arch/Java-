/*  Matrix multiplication	*/
import java.util.*;
class MatrixMultiplicationUser{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Row Size :");
	int rowSize=sc.nextInt();
	System.out.println("Enter the coloum Size :");
	int coloumSize=sc.nextInt();
	System.out.println("Enter the First Matrix element "+rowSize*coloumSize);
	int [][]firstMatrix=new int[rowSize][coloumSize];
	int [][]multiplication=new int[rowSize][coloumSize];
	
	for(int i=0;i<firstMatrix.length;i++){
		for(int j=0;j<firstMatrix[i].length;j++){
			firstMatrix[i][j]=sc.nextInt();
		}
	}
	
	for(int i=0;i<firstMatrix.length;i++){
		for(int j=0;j<firstMatrix[i].length;j++){
			System.out.print(firstMatrix[i][j]+"  ");
		}
		System.out.println(" ");
	}	
		
	System.out.println("Enter the seconds Matrix element "+rowSize*coloumSize);
	int [][]secondsMatrix=new int[rowSize][coloumSize];
	for(int i=0;i<secondsMatrix.length;i++){
		for(int j=0;j<secondsMatrix[i].length;j++){
			secondsMatrix[i][j]=sc.nextInt();
		}
	}
	System.out.println("Second matrix :");
	for(int i=0;i<secondsMatrix.length;i++){
		for(int j=0;j<secondsMatrix[i].length;j++){
			System.out.print(secondsMatrix[i][j]+"  ");
		}
		System.out.println(" ");
	}
	
	
	
	System.out.println("multiplication matrix:");
	
	
	for(int i=0;i<multiplication.length;i++){
		for(int j=0;j<multiplication[i].length;j++){
			multiplication[i][j]+=firstMatrix[i][j]*secondsMatrix[j][i];
			System.out.print(multiplication[i][j]+"  ");
		}
		System.out.println(" ");
	}
	
}
}