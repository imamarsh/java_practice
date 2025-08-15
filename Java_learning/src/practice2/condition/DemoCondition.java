package practice2.condition;

public class DemoCondition {

	public static void main(String[] args) {
		
		int balance = 200;
		boolean penalty = false;
		
		if (balance < 500) {
			penalty = true;
		}
		
		System.out.println("Balace is : " + balance);
		System.out.println("Penalty is: " + penalty);
				 
	}

}
