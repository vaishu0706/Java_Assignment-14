import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int num = sc.nextInt();

		int i = 1;
		while(i<=num) {

			if(num%i==0) {
				System.out.print(i+"\t");
			}
		i++;
		}
	}
}
