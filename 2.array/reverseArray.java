import java.util.Scanner;

public class reverseArray {

    //Enter element in the array
    public static void enterArray(int[] arr, Scanner s){
        System.out.print("how many element are in the array : ");
        int size = s.nextInt();

        for(int i=0; i<size; i++){
            System.out.print("Enter the element " + (1+i) + " : ");
            arr[i] = s.nextInt();
        }
        System.out.print("Your array is :");
        printArray(arr, size);
        reverseArray(arr, size, s);
    }

    
    //reverse the array
    public static void reverseArray(int[] arr, int size, Scanner s){
        int[] arr1 = new int[size];
        for(int i=0; i<size; i++){
            arr1[i] = arr[size-1-i];
        }
        System.out.print("The reverse of the array is :");
        printArray(arr1, size);
    }

     //print the array
    public static void printArray(int[] arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){

        Scanner s = new Scanner(System.in);

        int[] arr = new int[25];

        enterArray(arr, s);
    }
    
}
