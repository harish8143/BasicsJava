package Arrays;

public class Transpose {
	public static void main (String[]args) {
//	Transpose means.If the matrix is 2/3.Then we have to do the into 3/2
//	Example:1 2  5     This is 2/3 matrix then : 1   2
//	        3 4  6                               3   4
//	                                             5   6
		int a[][]= {{1,2,3},{4,5,6}};
		int b[][]= new int [a[0].length][a.length];
		for (int row=0;row<a.length;row++) {
			for (int col=0;col<a[row].length;col++) {
				b[col][row]=a[row][col];
			}
		}
		for(int i[]:b) {
			for(int j:i) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		
		
		
	}

}
