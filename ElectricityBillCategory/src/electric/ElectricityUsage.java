package electric;
import java.util.Scanner;


public class ElectricityUsage {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		int units = sc.nextInt();
		
		
		if (units<=100) {
			System.out.println("Low ussge");
		}else {
			if(units<= 300) {
			System.out.println("Medium usage");
			
		}else {
			System.out.println("high usage");
		}
		
	}
	sc.close();
	

}
}
