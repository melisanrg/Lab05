import java.util.Scanner;

public class Bonus {
    public static void main(String []args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter a number:");
        int n = scanner.nextInt();
        int result= fib (n);
        System.out.println("fibonacci(" +n+ "):"+ result);

    }

    public static int fib (int n){
        if (0 == n){
            return 0;
        } else if(n==1){
            return 1;
        }else{
            return fib(n - 1) + fib(n - 2);
        }
    }
}

