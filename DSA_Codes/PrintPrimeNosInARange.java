import java.util.Scanner;

class PrintPrimeNosInARange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter starting number:");
        int start = sc.nextInt();

        System.out.println("Enter ending number:");
        int end = sc.nextInt();

        for (int n = start; n <= end; n++) {

            boolean prime = true;

            if (n <= 1) {
                prime = false;
            }

            for (int i = 2; i <= n / 2; i++) {

                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(n + " ");
            }
        }
    }
}
