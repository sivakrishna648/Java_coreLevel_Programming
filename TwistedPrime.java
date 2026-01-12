import java.util.Scanner;
class TwistedPrime 
{
   public static boolean checkprime(int num)
	{
	   int count = 0;
	   for (int i = 1;i<=num;i++)
	   {
		   if(num%i == 0)
			   count++;
	   }
	   return count == 2;
   }
   public static void revprime(int num) {
        int rev = 0;
		int original = num;

        while (num > 0) {
            int ld = num % 10;
            rev = (rev * 10) + ld;
            num = num / 10;
        }

        System.out.println("Reversed number is: " + rev);

        if (checkprime(rev)) {
            System.out.println("Reversed number is also prime.");
            System.out.println(original + " is a Twisted Prime Number ");
        } else {
            System.out.println("Reversed number is NOT prime.");
            System.out.println(original + " is NOT a Twisted Prime Number ");
        }
    }



	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		 if (checkprime(num))
		 {
            System.out.println("number is prime ");
			revprime(num);
		 }


	}
}
