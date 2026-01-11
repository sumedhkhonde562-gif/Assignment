package check;

import java.util.Scanner;

public class MinimumBalanceCheck {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
	double balance= sc.nextDouble();
	
	
	
	if(balance >= 10000) {
		System.out.println("Balance OK");
	}
	else {
		System.out.println("Low Balance");
		
	}
	
	sc.close();
	}

}
