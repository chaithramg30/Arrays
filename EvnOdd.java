package Matrixproblem;
import java.util.Scanner;
public class EvnOdd{
	static int[] countEvn(int[][] mat) {
		int[] count = {0,0};
		for(int i =0;i< mat.length ;i++) {
			for(int j=0;j<mat[i].length;j++) {
				count[mat[i][j]%2]++;
			}
		}
		return count;
	}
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
			
			int ct []= countEvn(mat);
			System.out.println("number of even number : " + ct[0]);
			System.out.println("number of odd number : "+ ct[1]);
			
		}
	}

}

