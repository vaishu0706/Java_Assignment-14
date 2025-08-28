import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int temp = num;	
		int i = num;
		int val = 0;
		while(i>0) {

			int digit = i%10;
			val = val*10+digit;
	
		i/=10;
		}

		if(temp==val) {
			System.out.println(temp+" palindrome number");

		} else {
			System.out.println(temp+" not palindrome number");
		}
	}
}
