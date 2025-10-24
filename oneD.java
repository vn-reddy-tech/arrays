

public class oneD {

	
	public static void main(String[] args) {
		int[] exampleArray = {10,20,30,40,50};
		
		System.out.println("Using a traditional for loop: ");
		for(int i = 0; i < exampleArray.length; i++) {
			System.out.println(exampleArray[i] + " ");
		}
		
		System.out.println("\n");
	
	
	System.out.println("Using an enhanced for loop: ");
	
	for(int element : exampleArray) {
		System.out.println(element + " ");
	}
	}
}
