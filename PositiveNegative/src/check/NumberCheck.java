package check;
import java.util.Scanner;


public class NumberCheck {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		int number = sc.nextInt();
		
		if (number>0) {
			System.out.println("Postive");
		}else if (number<0) {
			System.out.println("Negative");
		}else {
			System.out.println("zero");
		}
			
		sc.close();
		
	}

}
