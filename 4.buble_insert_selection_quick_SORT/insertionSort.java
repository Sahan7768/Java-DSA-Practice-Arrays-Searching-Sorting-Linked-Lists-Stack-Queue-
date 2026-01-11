import java.util.Scanner;

public class insertionSort {

     //Print the array
    public static void printArray(int[] arr, int size){
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String[] args){

        Scanner s = new Scanner(System.in);

        int size = 0;
        
        boolean x = true;
        while(x){
            System.out.print("What is your array size : ");
            size = s.nextInt();
            if(size <= 0){
                System.out.println("Array size must be greater than 0.");
            } else {
                x = false;
            }
        }

        int[] arr = new int[size];
        
        
        System.out.print("Enter the element 1 : ");
        arr[0] = s.nextInt();

        for(int i=1; i<size; i++){
            System.out.print("Enter the element " + (i+1) + " : ");
            arr[i] = s.nextInt();
            int temp = arr[i];

            int j = i-1;

            while(j>=0 && arr[j] > temp){
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = temp;
        }

        System.out.print("Sorted array is : ");
        printArray(arr, size);
    }
}
