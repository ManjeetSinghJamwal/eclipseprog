package day18_09;

public class ReverseString {

	public static void main(String[] args) {
		String str = "manjeet";
		String revStr = "";
		int strLen = str.length();
		for (int i = strLen - 1; i >= 0; i--) {
			revStr = revStr + str.charAt(i);

		}

		System.out.println(revStr);
	}

}
