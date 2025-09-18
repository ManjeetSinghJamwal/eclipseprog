package day18_09;

public class LargeNumberInArray {
	public static void main(String[] args) {
		int arr[] = { 20, 30, 40, 10, 50, 60 };
		int arrLen = arr.length;
		int largeNumber = arr[0];
		int smallNumer = arr[0];
		for (int i = 0; i < arrLen; i++) {
			if (arr[i] > largeNumber) {
				largeNumber = arr[i];

			}
			if (arr[i] < smallNumer) {
				smallNumer = arr[i];
			}

		}
		System.out.println("LargeNumber" + largeNumber);
		System.out.println("SmallestNumber" + smallNumer);
	}

}
