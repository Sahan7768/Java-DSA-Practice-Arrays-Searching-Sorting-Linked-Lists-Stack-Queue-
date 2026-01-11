import java.util.Scanner;

public class binarySearch {

    // Print the Array
    public static void printArray(int[] arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }

    // Sort the array using insertion sort
    public static void sortTheArray(int[] arr,int size){
        
        for(int i=1; i<size; i++){
            int key = arr[i];
            int j = i-1;

            while(j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = key;
            
        }
        System.out.print("\nSorted array is : " );
        printArray(arr, size);
    }

    // binary search method
    public static void searchElement(int[] arr, int size, int element){
        int left = 0;
        int right = size - 1;

        while(left <= right){
            int mid = (left + right)/2;
            if(arr[mid] == element){
                System.out.println("Element " + element + " found at index: " + mid);
                return;
            }else if(arr[mid] < element){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        System.out.println("Element " + element + " not found in the array.");

    }

    public static void main(String[] args) {

        Scanner s  = new Scanner(System.in);

        int[] arr = {14,52,6,663,47,88,956,21,5,56,85};
        int size = arr.length;
        
        System.out.print("What is the element you want to search in the array : ");
        int element = s.nextInt();;

        sortTheArray(arr, size);
        searchElement(arr, size, element);

    }

}

