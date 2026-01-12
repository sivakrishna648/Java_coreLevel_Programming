import java.util.Scanner;
class spynumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		int pord = 1;
		while (num>0)
		{
			int ld = num%10;
			sum = sum + ld;
			pord = pord * ld;
			num = num/10;
		}
         System.out.println(sum);
		 System.out.println(pord);
		if (sum == pord)
		{
            System.out.println(temp+" is a spy number.");
		}
		else
		{
			System.out.println(temp+" is not a spy number.");
		}
	}
}
