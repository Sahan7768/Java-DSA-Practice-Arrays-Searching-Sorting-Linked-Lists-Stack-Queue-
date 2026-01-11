import java.util.Scanner;

public class copyArray {

    //Enter the element in array
    public static void enterElement(int arr[], int size, Scanner s){

        for(int i=0; i<size; i++){
            System.out.print("Enter Element " + (1+i) + ":");
            arr[i] = s.nextInt();
        }
        System.out.print("\nYour Array is : ");
        printArray(arr, size);
        copyArray(arr, size);

    }

    //Print the array
    public static void printArray(int[] arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //Copy the array
    public static void copyArray(int[] arr, int size){
        int[] arr1 = new int[20];
        for(int i=0; i<size; i++){
            arr1[i] = arr[i];
        }

        System.out.print("your coyyed array is : ");
        printArray(arr1, size);
    }



    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        int[] arr = new int[20];
        
        System.out.print("How many element you want to add Array : ");
        int size = s.nextInt();

        enterElement(arr, size, s);

    }
    
}
