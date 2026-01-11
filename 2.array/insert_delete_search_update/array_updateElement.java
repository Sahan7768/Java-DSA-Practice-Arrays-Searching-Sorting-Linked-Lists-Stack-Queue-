import java.util.Scanner;

public class array_updateElement {
    public static void main(String[] args) {
        
        // Update elemente in array
        
        int arr[] = new int[10];
        int size = 5;

        Scanner UserIn = new Scanner(System.in);
        
        System.out.print("Enter your Data : ");
        for(int i=0; i<size; i++){
            arr[i] = UserIn.nextInt();
        }

        System.out.print("What you want to update array element,Enter it index : ");
        int index = UserIn.nextInt();

        System.out.print("What is it value : ");
        int value = UserIn.nextInt();

        arr[index] = value;

        for (int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
