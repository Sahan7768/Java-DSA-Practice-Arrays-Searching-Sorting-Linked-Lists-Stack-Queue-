import java.util.Scanner;


public class array_insertElement {
    public static void main(String[] args) {

        // Insert elemente in array
        
        int arr[] = new int[10];
        int size = 5;

        Scanner UserIn = new Scanner(System.in);
        
        System.out.print("Enter your Data : ");
        for(int i=0; i<size; i++){
            arr[i] = UserIn.nextInt();
        }

        System.out.print("Befor inser data : ");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }System.out.println("");

        System.out.print("Enter the Index : ");
        int index = UserIn.nextInt();

        System.out.print("Enter the Element : ");
        int element = UserIn.nextInt();

        size++;

        for (int i = size; i>=index  ; i--){
            arr[i] = arr[i-1];
        }
        arr[index] = element;

        // After isert data in array
        System.out.print("After insert element : ");

        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }


    }
    
}


