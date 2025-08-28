import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int count = 0;
		int i = 1;
		while(i<=num) {

			if(num%i==0) {
				count++;
			}
		i++;
		}

		if(count!=2) {
			System.out.println(num+" is a Composite number");

		} else {
			System.out.println(num+" is not Composite number");
		}
	}
}
