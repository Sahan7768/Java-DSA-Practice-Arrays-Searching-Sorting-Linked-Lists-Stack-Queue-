import java.util.Scanner;

public class addTreeNumbers{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1,num2,num3;
        System.out.print("enter the First number : ");
        num1 = scanner.nextInt();
        System.out.print("enter the Second number : ");
        num2 = scanner.nextInt();
        System.out.print("enter the Thierd number : ");
        num3 = scanner.nextInt();

        int smallest = num1;

        if(num2 < smallest){
            smallest = num2;
        }else if(num3 < smallest){
            smallest = num3;
        }

        System.out.print("Smallest Number is : " + smallest);
    }
}