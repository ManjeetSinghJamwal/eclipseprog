package day_15_09;

public class Reverse_Example {

	public static void main(String[] args) {
		String str = "Manjeet";
		String revStr = "";
		int len = str.length();
		System.out.println(" Normal String:" + str);
		for (int i = len - 1; i >= 0; i--) {

			revStr = revStr + str.charAt(i);
		}

		System.out.println("Reverse string:" + revStr);
	}

}
