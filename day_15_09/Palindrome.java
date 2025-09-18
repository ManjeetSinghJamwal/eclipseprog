package day_15_09;

public class Palindrome {

	public static void main(String[] args) {
		String str = "Madam";
		String revStr = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			revStr = revStr + str.charAt(i);

		}
		if (str.equalsIgnoreCase(revStr)) {
			System.out.println(str + ": is a Palindrome");
		} else {
			System.out.println(str + ": is not a palindrome");
		}
	}

}
