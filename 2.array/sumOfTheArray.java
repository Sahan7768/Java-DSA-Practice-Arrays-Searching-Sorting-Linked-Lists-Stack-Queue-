
import java.util.Scanner;

public class sumOfTheArray {
    
    public static void printArray(int[] arr, int size){
        System.out.print("your array is :");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }System.out.println();
    }

    public static int sum(int[] arr, int size){
        int sum =0;
        for(int i=0; i<size; i++){
            sum =arr[i] +sum;
        }
        return sum;
    }


    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);

        int[] arr = new int[10];
        
        System.out.print("How many element are in your array :");
        int size = s.nextInt();

        for(int i=0; i<size; i++){
            System.out.print("Enter the element " + (i+1) + " : ");
            arr[i] = s.nextInt();
        }

        printArray(arr, size);
        int sum = sum(arr, size);
        System.out.println("The sum of the array is : " + sum );
        
    }
}
