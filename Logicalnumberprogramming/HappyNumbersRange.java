import java.util.Scanner;
public class HappyNumbersRange {

    public static boolean isHappy(int num) {
        int sum, digit;

        while (true) {
            sum = 0;

            while (num > 0) {
                digit = num % 10;
                sum += digit * digit;
                num /= 10;
            }

            if (sum == 1) {
                return true;
            }
            if (sum == 4) {
                return false;
            }

            num = sum;
        }
    }

   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the m value: ");
        int m = sc.nextInt();

        System.out.print("Enter the n value: ");
        int n = sc.nextInt();

        System.out.println("Happy numbers from " + m + " to " + n + ":");

        for (int i = m; i <= n; i++) {
            if (isHappy(i)) {
                System.out.print(i + " ");
            }
        }
           System.out.println();
    }
}
