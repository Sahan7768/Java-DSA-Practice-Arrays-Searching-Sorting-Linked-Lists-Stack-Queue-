import java.util.Scanner;

public class sumAllPinteger {

    public static int recursiveSum(int num){
        if(num <= 0)
            return 0;
        return (num + recursiveSum(num-1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n ;
        System.out.print("Enter the needed numbers count : ");
        n = scanner.nextInt();

        int sum = recursiveSum(n);
        System.out.println("Sum of Integer : " + sum);

    }
}

