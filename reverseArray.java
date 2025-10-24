
public class reverseArray {
	
	public static void main(String[] args) {
		int[] bookPages = {1,2,3,4,5};
		for(int i = 0; i < bookPages.length; i++) {
			int temp = bookPages[i];
			bookPages[i] = bookPages[bookPages.length - i -1];
			bookPages[bookPages.length - i - 1] = temp;
			
			System.out.println(bookPages[i]);
		}
	}

}
