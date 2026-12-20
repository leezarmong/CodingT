package Coding20261221;

public class ReturnDifferentValues {

	/**
	 * 양의 정수 n이 매개변수로 주어질 때, n이 홀수라면 n 이하의 홀수인 모든 양의 정수의 합을 return 하고 n이 짝수라면 n 이하의
	 * 짝수인 모든 양의 정수의 제곱의 합을 return 하는 solution 함수를 작성해 주세요.
	 */

	public int solution(int n) {
		int sum = 0;

		if (n % 2 != 0) { // 홀수
			for (int a = 1; a <= n; a += 2) { // 홀수 짝수만을 계산하기위해 2씩 더함.
				sum += a;
			}
		} else { // 짝수
			for (int a = 2; a <= n; a += 2) {
				sum += a * a;
			}
		}

		return sum;
	}

	public static void main(String[] args) {

	}
}
