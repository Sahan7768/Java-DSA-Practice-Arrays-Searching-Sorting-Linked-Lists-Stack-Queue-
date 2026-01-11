import java.util.Scanner;

public class insertElementArray {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int[] arr = new int[15];
        int index, element, size;
        System.out.print("How many element you entered in array :");
        size= s.nextInt();
        for(int i = 0; i<size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = s.nextInt();
        }
        System.out.print("Your array: ");
        for(int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\nWhere you want to add the element,Enter the element index :");
        index = s.nextInt();
        System.out.print("What is value of element :");
        element = s.nextInt();
        insertElement(arr, index, element,size);
    }

    public static void insertElement(int[] arr, int index, int element,int Asize) {
        for(int i = Asize ; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        Asize++;
        arr[index] = element;
        System.out.print("Array after inserting element: ");
        for(int i = 0; i < Asize; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}