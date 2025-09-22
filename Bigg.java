package Matrixproblem;

public class Bigg {
public static void main(String[] args) {
	int[][] mat = {{10,20,30,40},{50,60,70,80},{90,100,120,130}};
	int big = 0;
	for(int i = 0;i < mat.length;i++) {
		for(int  j = 0;j < mat[i].length;j++) {
			if(big < mat[i][j]) {
				big = mat[i][j];
			}
		}
		
	}
	System.out.println("Biggest number is " +big);
			
}
}
