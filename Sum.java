package Matrixproblem;

public class Sum {
public static void main(String[] args) {
	int[][] mat = {{10,20,30,40},{50,60,70,80},{90,100,120,130}};
	int sum = 0;
	for(int i =0;i<mat.length;i++) {
		for(int  j = 0;j<mat[i].length;j++) {
			sum = sum+mat[i][j];
		}
		
	}
	System.out.println("sum of these elments is " +sum);
}
}

