package staticpkg;

public class TestCal {

	public static void main(String[] args) {
//		Calculator c1 = new Calculator(); //We cannot create objects of utility class
		
		
		//we can directly call static method in another static method
		int sum = Calculator.addTwo(10, 20);
		System.out.println(sum);
		
		System.out.println(Math.sqrt(25));
	}

}
