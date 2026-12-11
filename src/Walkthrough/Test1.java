package Walkthrough;

class calculator{
	int sq(int num) {
		return num*num;
	}
}

public class Test1 {

	public static void main(String[] args) {
		int n = 9;
		calculator c1 = new calculator();
		int result = c1.sq(n);
		System.out.println(result);
		
		
		

	}

}
