package staticpkg;

public class SBIATM {

	public static void main(String[] args) {
		SBIBank u1 = new SBIBank();
		u1.withdraw(200); // 800
		SBIBank u2 = new SBIBank();
		u2.withdraw(900); // (800-900)= -100

	}

}
