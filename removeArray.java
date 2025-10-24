
public class removeArray {

	public static void main(String[] args) {
		int[] array = {1,2,3,4,5,6};
		int remove = 2;
		
		int[] newArray = new int[array.length-1];
		System.arraycopy(array, 0, newArray, 0, remove);
		System.arraycopy(array, remove + 1, newArray,remove, array.length - remove - 1);
		
		
		for(int num:newArray) {
			System.out.println(" "+ num);
		}
	}
}
