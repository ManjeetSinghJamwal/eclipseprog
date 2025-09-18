package day18_09;

public class VowelConsonantSymbolCounter {
	public static void main(String[] args) {
		String str = "Software*%@&@Services";
		int ls = str.length();
		int vowel = 0;
		int consonent = 0;
		int symbol = 0;
		for (int i = 0; i < ls; i++) {
			char ch = str.toLowerCase().charAt(i);
			if (Character.isAlphabetic(ch)) {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					System.out.println("vowel : " + ch);
					vowel++;
				} else {
					System.out.println("Consonents : " + ch);
					consonent++;
				}
			} else {
				System.out.println("symbol : " + ch);
				symbol++;
			}

		}
		System.out.println("sumary");
		System.out.println("count_vowel : " + vowel);
		System.out.println("count_consonent : " + consonent);
		System.out.println("count_symbol : " + symbol);
	}
}
