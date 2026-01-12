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

        System.out.println("Happy numbers from 1 to 100:");

        for (int i = 1; i <= 100; i++) {
            if (isHappy(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
