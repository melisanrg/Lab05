import java.util.Scanner;

public class sc2 {
    public static void main(String []args){
        Scanner scanner= new Scanner(System.in);

        System.out.print("Enter the base number: ");
        long base = scanner.nextLong();

        System.out.print("Enter the exponent: ");
        int exp = scanner.nextInt();

        long result = power(base, exp);

        System.out.println("power of (" + base + "^" + exp +  "):"+ result);

    }

    public static long power(long base, int exp){
        if (exp==0){
            return 1;
        } else{
            return base * power(base, exp - 1);
        }
    }
}



