import java.util.Scanner;

public class USL_TC_IS_2022_COM_45 {
    public static void main(String[] args) {

        // Delete Element in Array
        
        Scanner UserIn = new Scanner(System.in);

        int arr[] = new int[10];
        int size;

        System.out.print("Enter how many elements you want to enter in array : ");
        size = UserIn.nextInt();

        System.out.print("Enter Element in arr : ");
        for (int i = 0; i < size; i++) {
            arr[i] = UserIn.nextInt();
        }

        System.out.print("your arrayt : ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
        UserIn.close();
    }
}