
package Matrixproblem;
import java.util.*;
public class ReadMatrix {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the order of matrix( row * col )");
		int row = scan.nextInt();
		int col = scan.nextInt();
		int[][] mat = new int[row][col];
		System.out.println("Enter " + row*col + "Elements row wise");
		for(int i=0;i<mat.length;i++) {
			for(int j=0;j<mat[i].length;j++) {
				mat[i][j] = scan.nextInt();
			}
		}
		System.out.println("Matrix elements are ");
		{
			for(int i=0;i<mat.length;i++) 
			{
				for(int j=0;j<mat[i].length;j++) 
				{
					System.out.print(mat[i][j]+" ");
				}
				System.out.println();
			}
		}
	}

}
