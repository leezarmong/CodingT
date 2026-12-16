package Coding20261217;

import java.util.Scanner;

public class MultiplesofN {

	/**
	 * 정수 num과 n이 매개 변수로 주어질 때, num이 n의 배수이면 1을 return n의 배수가 아니라면 0을 return하도록
	 * solution 함수를 완성해주세요.
	 */

	public int solution(int num, int n) {

		if (num % n == 0) {

			return 1;
		}
		return 0;
	}

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int num = scan.nextInt();
		int n = scan.nextInt();

		MultiplesofN mn = new MultiplesofN();

		int reuslt = mn.solution(num, n);
		System.out.println(reuslt);

	}
}
