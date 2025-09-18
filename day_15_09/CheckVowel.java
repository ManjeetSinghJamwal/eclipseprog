package day_15_09;

public class CheckVowel {

	public static void main(String[] args) {
		String str = "welcome to hyderbad";
		int count = 0;
		int consnantcount = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (Character.isLetter(ch)) {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					System.out.println("'" + ch + "' is a vowel.");
					count++;
				} else {
					System.out.println("'" + ch + "' is a consonant.");
					consnantcount++;

				}
			} else {
				System.out.println("'" + ch + "' is not a letter. Skipping.");
			}

		}
		System.out.println("\n Summary");
		System.out.println("count vowels :" + count);
		System.out.println("consnantcount :" + consnantcount);
	}
}