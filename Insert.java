public class Insert {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int element = 23;  // value to insert
        int insert = 2;    // index position to insert at

        int[] newArray = new int[array.length + 1];

        System.arraycopy(array, 0, newArray, 0, insert);

        newArray[insert] = element;

        System.arraycopy(array, insert, newArray, insert + 1, array.length - insert);

        
        System.out.print("New Array: ");
        for (int num : newArray) {
            System.out.print(num + " ");
        }
    }
}
