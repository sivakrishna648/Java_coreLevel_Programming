import java.util.Scanner;

class SumOfTheDigitsAndFactors {

    public static int sumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            int ld = num % 10;
            sum += ld;
            num /= 10;
        }
        return sum;
    }

    public static void printFactors(int num) {
        System.out.print("Factors of " + num + ": ");
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number: ");
        int num = sc.nextInt();

        int sum = sumOfDigits(num);
        System.out.println("Sum of digits of " + num + " = " + sum);

        printFactors(num);
        sc.close();
    }
}

