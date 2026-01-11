import java.util.Scanner;

public class inputElementToArray {

    // input Element to the array method
    public static int inputsArray(int[] arr, Scanner s) {
        int size;
        System.out.print("How many elements you want to enter in the array (Should be less than 15): ");
        size = s.nextInt();

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = s.nextInt();
        }

        System.out.print("Your array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return size;
    }

    // insert at the beginning method
    public static int insertAtBeginning(int[] arr, int size, Scanner s) {
        if (size >= arr.length) {
            System.out.println("Array is full. Cannot insert.");
            return size;
        }
        System.out.print("\nEnter the element to insert at the beginning: ");
        int element = s.nextInt();
        // Shift elements to the right
        for (int i = size; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = element;
        size++;
        System.out.print("Array after inserting element at the beginning: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return size;
    }

    // insert at the specific index method
    public static int insertAtIndex(int[] arr, int size, Scanner s) {
        if (size >= arr.length) {
            System.out.println("Array is full. Cannot insert.");
            return size;
        }
        System.out.print("\nEnter the index where you want to insert the element (0 to " + size + "): ");
        int index = s.nextInt();
        if (index < 0 || index > size) {
            System.out.println("Invalid index. Please enter a valid index.");
            return size;
        }
        System.out.print("Enter the element to insert at index " + index + ": ");
        int element = s.nextInt();
        // Shift elements to the right
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = element;
        size++;
        System.out.print("Array after inserting element at index " + index + ": ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return size;
    }

    // insert at the end method
    public static int insertAtEnd(int[] arr, int size, Scanner s) {
        if (size >= arr.length) {
            System.out.println("Array is full. Cannot insert.");
            return size;
        }
        System.out.print("\nEnter the element to insert at the end: ");
        int element = s.nextInt();
        arr[size] = element;
        size++;
        System.out.print("Array after inserting element at the end: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return size;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] arr = new int[15];

        // input Element to the array(call method)
        int size = inputsArray(arr, s);

        System.out.println("Where you want to add the element, enter the number of that");
        System.out.println("1. Insert at the beginning");
        System.out.println("2. Insert at the end");
        System.out.println("3. Insert at a specific index");
        System.out.print("Enter your choice (1, 2, or 3): ");
        int choice = s.nextInt();

        switch (choice) {
            case 1:
                size = insertAtBeginning(arr, size, s);
                break;
            case 2:
                size = insertAtEnd(arr, size, s);
                break;
            case 3:
                size = insertAtIndex(arr, size, s);
                break;
            default:
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
        }
    }
}
