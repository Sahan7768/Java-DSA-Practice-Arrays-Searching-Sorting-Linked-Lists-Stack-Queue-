import java.util.Scanner;

public class atTheBegining{
    public static void main(String[] args) {
        
        int [] arr = {1, 2, 3, 4, 5, 6, 7};
        int size = arr.length;

        insertBedining(arr, size);
    }

    public static void insertBedining(int[] arr, int size) {
        Scanner s = new Scanner(System.in);

        int element;
        System.out.print("Enter the element to insert at the beginning:");
        element = s.nextInt();


        int[] newArr = new int[size+1];

        newArr[0] = element;

        for (int i = 0; i < size; i++) {
            newArr[i + 1] = arr[i];
        }

        System.out.print("Array after inserting element at the beginning: ");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}
