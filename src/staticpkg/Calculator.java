package staticpkg;

//Utility Class
public class Calculator {
	private Calculator() { // private constructor
	}

//int addTwo(int n1, int n2) { //instance method
//	return n1 + n2;
	static int addTwo(int n1, int n2) { // static method
		return n1 + n2;

	}
}