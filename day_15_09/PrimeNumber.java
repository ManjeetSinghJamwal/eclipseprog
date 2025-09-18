package day_15_09;

public class PrimeNumber {

	public static void main(String[] args) {
		int num = 13;
		Boolean isPime = true;
		if (num <= 1) {
			isPime = false;

		} else {
			for (int i = 2; i <= num / 2; i++) {
				if (num % i == 0) {
					isPime = false;
					break;
				}
			}

			if (isPime) {
				System.out.println(num + ": is a prime Number");
			} else {
				System.out.println(num + ": is not a prime Number");
			}
		}

	}

}
