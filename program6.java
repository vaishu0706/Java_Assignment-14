import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int num = sc.nextInt();
	
		int i = num;
		while(i>0) {

			int digit = i%10;
			System.out.print(digit);
	
		i/=10;

		}
	}
}
