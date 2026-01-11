import java.util.Scanner;

public class array_searchElement {
    public static void main(String[] args) {
        
        // Search elemente in array
        
        int arr[] = new int[10];
        int size = 5;

        Scanner UserIn = new Scanner(System.in);
        
        System.out.print("Enter your Data : ");
        for(int i=0; i<size; i++){
            arr[i] = UserIn.nextInt();
        }

        System.out.print("What Element value you want to chek inside the array : ");
        int element = UserIn.nextInt();

        int in=0;
        for (int i = 0; i < size; i++) {
            if(element == arr[i]){
                System.out.println("Your enter element in inside the array and it's index is " + i );
                in++;
            }else if(i==size-1 && in ==0){
                System.out.println("Your element isn't inside an array");
            }
        }
    }
}
