import java.util.Scanner;

public class linearSearchUsingRecursion {

    public static void linearSearch(int [] arr, int element, int index, int size){

        if(index != size-1 && arr[index] == element){
            System.out.println("Elment " + element +  " found at index : " + index);
            return;
        }else if(index != size-1){
            index++;
            linearSearch(arr, element, index, size);
        }else{
            System.out.println("Element Not found in the array.");
        }
    }

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        int [] arr = {1,54,78,52,14,96,32,42,65,21,15};
        
        System.out.print("Enter the element you want to search in the array:");
        int element = s.nextInt();
        int index = 0;
        int size = arr.length;
        
        linearSearch(arr, element, index, size);
    }
}
