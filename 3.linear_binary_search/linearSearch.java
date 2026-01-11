import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {
        Scanner s = new Scanner (System.in);

        int[] arr = {1,2,3,4,5,6,7,8,9};
        int element;

        System.out.print("what element you want to search in array :");
        element = s.nextInt();

        for(int i =0; i<arr.length; i++){
            if(arr[i] ==  element){
                System.out.println("Element " + element + " found at index: " + i);
                break;
            }else if(i == arr.length - 1) {
                System.out.println("Element " + element + " not found in the array.");
            }
        }
    }
}
