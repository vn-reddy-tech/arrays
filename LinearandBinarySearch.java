import java.util.Arrays;

public class LinearandBinarySearch {

	public static void main(String[] args) {
		
		//linear search
		int[] array = {1,2,3,4,5};
		int target = 3;
		
		for(int i = 0; i < array.length; i++) {
			if(array[i] == target) {
				System.out.println("Found at index " + i);
				break;
			}
		}
		
		
		//Bineary search
		
		Arrays.sort(array);
		int index = Arrays.binarySearch(array, target);
		
		if(index >= 0) {
			System.out.println("Found at index " + index);
		}
		
		}
	}
	

