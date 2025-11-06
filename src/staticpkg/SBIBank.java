package staticpkg;

public class SBIBank {
//	int balance = 1000;//instance variable
	static int balance = 1000; //-100

	void withdraw(int amt) {

		balance = balance - amt;
		System.out.println(balance);

	}
}
