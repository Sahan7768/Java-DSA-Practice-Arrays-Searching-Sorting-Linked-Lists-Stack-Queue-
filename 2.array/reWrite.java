
import java.util.Scanner;


public class reWrite {

    //Enter Elements to Array Methode
    public static void element(int[] arr, int size, Scanner s) {
        for(int i=0; i<size; i++){
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i] = s.nextInt();
        }
        printArray(arr,size);
        System.out.println();
    }

    //Print Array Methode
    public static void printArray(int[] arr,int size){
        System.out.print("\nYour Array is : ");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //Insert at Beginning Methode
    public static void addBeginning(int[] arr, int size, Scanner s){
        System.out.print("Enter the element you want to add at the Beginning of the array: ");
        int element = s.nextInt();

        for(int i=size  ; i>=0; i--){
            arr[i+1] = arr[i];
        }
        arr[0] = element;
        size++;
        printArray(arr, size);
    }

    //Insert at the Specific Index Methode
    public static void addToIndex(int[] arr, int size, Scanner s){
        System.out.print("Enter the element index : ");
        int index = s.nextInt();

        System.out.print("Enter the element you want to add at the array: ");
        int element = s.nextInt();

        for(int i=size; i>=index; i--){
            arr[i+1] = arr[i];
        }
        arr[index] = element;
        size++;
        printArray(arr, size);
    }

    //Insert at the End Methode
    public static void addEnd(int[] arr, int size, Scanner s){
        System.out.print("Enter the element you want to add at the end of the array: ");
        int element = s.nextInt();

        arr[size] = element;
        size++;
        printArray(arr, size);
    }


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int[] arr = new int [15];

        System.out.print("How many element do you want to add the array(increase the 15) : ");
        int size = s.nextInt();
    
        element(arr, size, s);
        System.out.println("-----------------------------------------------------");
        System.out.println("1.Enter the element at the Beginning\n2.Enter the element at the Specific Index\n3.Enter the element at the end");
        System.out.println("-----------------------------------------------------");
        System.out.print("Where you want to add the element,Enter the number of your choise : ");
        int choise = s.nextInt();

        switch(choise){
            case 1:
                addBeginning(arr, size, s);
                break;
            case 2:
                addToIndex(arr, size, s);
                break;
            case 3:
                addEnd(arr, size, s);
                break;
            default:
                System.out.println("Invalid choise.Please enter 1, 2, or 3 ");
        }

    }
}
