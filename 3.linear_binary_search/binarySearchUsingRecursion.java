import java.util.Scanner;

public class binarySearchUsingRecursion {

    // Print the Array
    public static void printArray(int[]arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }


    // Sort the array using insertion sort
    public static void sortArray(int[] arr, int size){
        
        for(int i=1; i<size; i++){
            int key = arr[i];
            int j = i-1;

            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }

        System.out.print("sorted array is : ");
        printArray(arr, size);
    }


    //binary searching using recursion function
    public static void binarySearch(int [] arr,int size ,int left, int right, int element){
        int mid  = 0;
        if(left <= right){
            mid = (left + right)/2;

            if(arr[mid] == element){
                System.out.println("element " + element + " found at index " + mid);
                return;
            }else if(arr[mid]<element){
                left = mid + 1;
                binarySearch(arr, size, left, right, element);
            }else{
                right = mid - 1;
                binarySearch(arr, size, left, right, element);
            }
        }else{
            System.out.println("Element " + element + " is not founded in an array");
        }
    }


    public static void main(String[] args){

        Scanner s = new Scanner(System.in);

        int[] arr = {54,34,65,21,76,4,33,98,45,42,63,75,74,90};
        int size = arr.length;
        int right = size-1;
        int left = 0;

        System.out.print("What is the element you want to search in the array : ");
        int element = s.nextInt();

        System.out.print("Unsorted array is : ");
        printArray(arr, size);

        System.out.print("Sorted array is : ");
        sortArray(arr, size);

        binarySearch(arr, size, left, right, element);
    }
}
