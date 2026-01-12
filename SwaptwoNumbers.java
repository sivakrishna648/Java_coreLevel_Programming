import java.util.Scanner;
class SwaptwoNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("before swaping of a: ");
		int a = sc.nextInt();
		System.out.print("before swaping of b: ");
		int b = sc.nextInt();
		 
		int temp = a;
		a = b;
		b = temp;
		System.out.println("after swaping of a: "+a);
		System.out.println("after swaping of b: "+b);
	}
}
