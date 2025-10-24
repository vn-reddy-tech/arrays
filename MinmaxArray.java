
public class MinmaxArray {

	public static void main(String[] args) {
		int[] array = {45,12,4,5,33,99,90};
		
		int minValue = array[0];
		int maxValue = array[0];
		
		for(int num: array) {
			if(num < minValue) {
				minValue = num;
			}
			if(num > maxValue) {
				maxValue = num;
			}
		}
		
		System.out.println("Minimum value: " + minValue);
		System.out.println("Maximum value: " + maxValue);
		
		
	}
	
}
