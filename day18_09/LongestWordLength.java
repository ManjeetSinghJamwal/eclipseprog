package day18_09;

public class LongestWordLength {
	public static void main(String[] args) {

		String sentence = "Java is a popular programming language.";
		String[] words = sentence.trim().split("\\s+");
		String longWord = "";
		int maxLenth = 0;
		for (String word : words) {
			if (word.length() > maxLenth) {
				maxLenth = word.length();
				longWord = word;

			}

		}
		System.out.println(longWord);
		System.out.println(maxLenth);
	}
}