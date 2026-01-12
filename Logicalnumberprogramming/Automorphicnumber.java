import java.util.Scanner;
class Automorphicnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		int expo = 1;
		int sqrt = num*num;
		while (num>0)
		{
			num = num/10;
			count++;
			expo = expo*10;
			

		}
		System.out.println("sqrt of"+temp+" = " +sqrt);
		System.out.println("number of digits "+count);
		int ld = sqrt%expo;
			if (temp ==ld)
			{
               System.out.println(temp+" is a automorphic");
			}
			else
		{
               System.out.println(temp+" is not a automorphic");
			}
	}
}
