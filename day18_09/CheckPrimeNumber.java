package day18_09;

public class CheckPrimeNumber {
	public static void main(String[] args) {
		int num = 0;
		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false;

		} else {
			for (int i = 2; i <= num / 2; i++) {
				if (num % i == 0) {
					isPrime = false;
				}
			}
		}
		if (isPrime) {
			System.out.println(num + " : is a prime Number");
		} else {
			System.out.println(num + " : is not a prime Number");
		}
	}

}
