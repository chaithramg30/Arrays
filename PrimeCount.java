package Matrixproblem;

import java.util.Scanner;
public class PrimeCount {
	static boolean isPrime(int ele) {
		if(ele<=1) {
			return false;
			}
		for(int i = 2;i*i<=ele ;i++) {
			if(ele % 2 == 0) {
				return false;
			}
		
		}
		return true;
	}
	static int countPrime(int[][] x) {
		int count = 0;
		for(int i =0;i<x.length;i++)
			for(int j =0;j<x[i].length;j++) {
				if(isPrime(x[i][j]))
					count++;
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
			int pc = countPrime(mat);
			System.out.println("Number of prime is " +pc);
		}
	}

}
