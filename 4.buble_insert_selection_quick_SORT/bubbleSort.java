
public class bubbleSort {

    public static void printArray(int[] arr , int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println("");
    }

    public static void main(String[] args){

        int[] arr = {5, 2, 4, 1, 3, 8, 7, 6};
        int size = arr.length;

        System.out.print("\nUnsorted array is : ");
        printArray(arr, size);

        for(int i=0; i<size-i-1; i++){
            for(int j=0; j<size-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] =arr[j+1];
                    arr[j+1] = temp;
                }
            }

        }
        System.out.print("Sorted array is : ");
        printArray(arr, size);
    }

}
    