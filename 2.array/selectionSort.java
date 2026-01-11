public class selectionSort {

    //Print the array
    public static void printArray(int []arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }

    //selection sort method
    public static void  selectionSort(int[] arr, int size){
        for(int i=0; i<size-1; i++){
            int min_index =i;
            for(int j=i+1; j<size; j++){
                if(arr[j] < arr[min_index]){
                    min_index = j;
                }
            }
            int temp =arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }

        System.out.print("Sorted Array is : ");
        printArray(arr, size);
    }

    public static void main(String[] args){
        int[] arr = {12,7,54,9,25,40,30,89,60,27};
        int size = arr.length;

        System.out.print("Unsorted Original Array is : ");
        printArray(arr, size);

        selectionSort(arr, size);
    }
}
