import java.util.Arrays;

public class copyArray {

	public static void main(String[] args) {
		int[] originalArray= {1, 2, 4, 5, 6};
		int[] copyArray1 = new int[originalArray.length];
		
		for(int i = 0; i < originalArray.length; i++) {
			copyArray1[i] = originalArray[i];
			
		}
		System.out.println("copy using a loop: " + Arrays.toString(copyArray1));
		
		int[] copyArray2 = new int[originalArray.length];
		
		System.arraycopy(originalArray, 0, copyArray2, 0, originalArray.length);
		System.out.println("copy using System.arraycopy(): " + Arrays.toString(copyArray2));
		
		int[] copyArray3 = Arrays.copyOf(originalArray, originalArray.length);
		System.out.println("Copy using Arrays.copyOf(): " + Arrays.toString(copyArray3));
	}
	
}
