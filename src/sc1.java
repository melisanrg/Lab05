import java.util.Scanner;

public class sc1 {
    public static void main(String []args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter a number:");
        int n = scanner.nextInt();
        int result= sumDigits(n);
        System.out.println("sumDigits(" +n+ "):"+ result);

    }

    public static int sumDigits (int n){
        if (n < 10){
            return n;
        } else{
            return (n % 10) + sumDigits(n / 10);
        }
    }
}

