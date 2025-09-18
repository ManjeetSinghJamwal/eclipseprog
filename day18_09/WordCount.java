package day18_09;

public class WordCount {
	public static void main(String[] args) {
		String sentence = "Java is a popular programming language.";
		String[] words = sentence.trim().split("\\s+");

		System.out.println("Sentence : " + sentence);
		System.out.println("wordlength : " + words.length);

	}

}
