import java.util.Arrays;

public class ArrayEquality {
	
	public static void main(String[] args) {
		int[] array1 = {1,2,3,4,5};
		int[] array2 = {2,3,4,5,6};
		int[] array3 = {1,2,3,4,5};
		
		boolean isEquality1and2 = Arrays.equals(array1, array2);
		boolean isEquality2and3 = Arrays.equals(array2, array3);
		boolean isEquality1and3 = Arrays.equals(array1, array3);
		
		
		System.out.println("Are Array1 and Array2 equal?" +" "+ isEquality1and2);
		System.out.println("Are Array2 and Array3 equal?" +" "+ isEquality2and3);
		System.out.println("Are Array1 and Array3 equal?" +" "+ isEquality1and3);
	}

}
