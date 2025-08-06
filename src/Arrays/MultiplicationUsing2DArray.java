package Arrays;

public class MultiplicationUsing2DArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] a = {
						{1,2},
						{3,4}
					};
		int[][] b = {
						{1,2},
						{3,4}
                    };
		
		int[][] c = new int[a.length][b[0].length];
		
		if(a[0].length == b.length) {
			for(int row = 0; row < a.length; row++) {
				for(int col = 0; col < b[0].length; col++) {
					int result = 0;
					for(int repeat = 0; repeat < b.length; repeat++) {
						result+= a[row][repeat] * b[repeat][col];
						
						c[row][col] = result;
					}
                }
                ;
			}
		}
		else {
			System.out.println("Multiplication not possible");
		}
		
		for(int i[] : c) {
			for(int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}

}


