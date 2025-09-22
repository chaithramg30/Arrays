package Matrixproblem;

public class Avg {
	public static void main(String[] args) {
		int[][] mat = {{10,20,30,40},{50,60,70,80},{90,100,120,130}};
		int sum = 0;
		
		int count = 0;
		for(int i =0;i<mat.length;i++) {
			for(int  j = 0;j<mat[i].length;j++) {
				sum = sum+mat[i][j];
				count++;
			}
			
		}
		System.out.println("Average of these elments is " +sum/count);
	}

}
