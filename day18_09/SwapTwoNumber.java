package day18_09;

public class SwapTwoNumber {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("Before Swap " + "a:" + a + "|" + "b:" + b);
		a = a + b;// 10+20=30
		b = a - b;// 30-20=10
		a = a - b;// 30-10=20
		System.out.println("After Swap " + "a:" + a + "|" + "b:" + b);

	}

}
