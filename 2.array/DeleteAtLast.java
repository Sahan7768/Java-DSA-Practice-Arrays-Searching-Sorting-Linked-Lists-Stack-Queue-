public class DeleteAtLast {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int size = arr.length;

        size--;

        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
