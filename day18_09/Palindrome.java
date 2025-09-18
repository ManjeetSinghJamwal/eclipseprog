package day18_09;

public class Palindrome {

	public static void main(String[] args) {
		String str = "Madam";
		String revStr = "";
		int strLen = str.length() - 1;
		for (int i = strLen; i >= 0; i--) {
			revStr = revStr + str.charAt(i);

		}
		if (str.equalsIgnoreCase(revStr)) {
			System.out.println(str + ": is a palindrome");
		} else {
			System.out.println(str + ": is Not a palindrome");
		}
	}

}
