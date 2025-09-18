package day18_09;

public class Armstrong {
	public static void main(String[] args) {

		int num = 153;
		int orgNum = num;
		int sum = 0;
		while (num > 0) {
			int digit = num % 10;
			sum = sum + (digit * digit * digit);
			num = num / 10;

		}
		if (sum == orgNum) {
			System.out.println(orgNum + ": is an Armstrong numbe");

		} else {
			System.out.println(orgNum + ": is not Armstrong numbe");
		}
	}
}