public class DeleteAtTheBeginning {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int size = arr.length;
        
        for(int i = 0; i < size-1; i++){
            arr[i] = arr[i+1];
        }
        size--;

        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
