import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        int fact = num;

        for (int i = num-1; i >=1 ; i--) {
            fact *= i;
        }

        System.out.println("Factorial of " + num + " : " + fact);
    }
}
