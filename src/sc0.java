import java.util.Scanner;

public class sc0 {
    public static void main(String []args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter a number:");
        int n = scanner.nextInt();
        int result= factorialN(n);
        System.out.println("factrorial(" +n+ "):"+ result);

    }

    public static int factorialN (int n){
        if (n ==0){
            return 1;
        } else{
            return n * factorialN(n-1);
        }
    }
}
