import java.util.Scanner;

public class atTheEnd {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5, 6, 7};
        int size = arr.length;

        insertEnd(arr, size);
    }

    public static void insertEnd(int[] arr, int size) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the element to insert at the End of array :");
        int element = s.nextInt();
        int[] newArr = new int[size + 1];

        // Copy old elements
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }
        // Insert new element at the end
        newArr[size] = element;

        // Print the new array
        System.out.print("Array after inserting element at the end: ");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}
