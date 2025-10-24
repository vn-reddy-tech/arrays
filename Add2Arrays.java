public class Add2Arrays {

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 6};
        int[] array2 = {7, 8, 9, 5, 6, 4, 0};
        int[] mergeArray = new int[array1.length + array2.length];

        System.arraycopy(array1, 0, mergeArray, 0, array1.length);
        System.arraycopy(array2, 0, mergeArray, array1.length, array2.length);

        // Print merged array
        System.out.print("Merged Array: ");
        for (int num : mergeArray) {
            System.out.print(num + " ");
        }
    }
}
