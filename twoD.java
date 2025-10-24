

public class twoD {

	
	public static void main(String[] args) {
		int [][] exampleArray = {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		
		System.out.println("Using nested traditional for loops: ");
		for(int i = 0; i < exampleArray.length; i++) {
			for(int j = 0; j< exampleArray.length; j++) {
				System.out.println(exampleArray[i][j]);
			}
			System.out.println();
		}
		
		System.out.println();
		System.out.println("Using neasted enhanced for Loops: ");
		for(int [] row : exampleArray) {
			for(int  elements : row) {
				System.out.println(elements  + " ");
			}
			
			System.out.println();
		}
	}
	
}
