import java.util.Scanner;

public class selectionSort {

    //print array
    public static void ptintArray(int []arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");

        }
        System.out.println("");
    }
    
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        int temp = 0;
        int[] arr = {5, 2, 4, 1, 3, 8, 7, 6};
        int size = arr.length;
        System.out.print("Unsorted array is : ");
        ptintArray(arr, size);
        
        for(int i=0; i<size-1; i++){
            int minIndex = i;
            for(int j=i+1; j<size; j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;

                }
            }
            temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        System.out.print("Sorted array is : ");
        ptintArray(arr, size);
    }
}
