
import java.util.Scanner;
class Evilnumberarenot 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int binary = 0;
		int temp = num;
		int count = 0;
		int place = 1;
		while (num>0)
		{
			int rem = num%2;
             if(rem==1)
		{
			count++;
		}
			binary = binary +(rem*place);
			place = place * 10;
			num = num/2;
		}
        System.out.println("no of 1`s = "+count);
        System.out.println("binary number of"+temp+"="+binary);
		if (count%2==0)
		{
			System.out.println(temp+" is a evil number");
		}
		else
		{
			System.out.println(temp+" is not a evil number");
		}
	}
}

	