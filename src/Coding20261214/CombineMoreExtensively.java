package Coding20261214;

import java.util.Scanner;

public class CombineMoreExtensively {

	/**
	 * 연산 ⊕는 두 정수에 대한 연산으로 두 정수를 붙여서 쓴 값을 반환합니다. 예를 들면 다음과 같습니다. 12 ⊕ 3 = 123 3 ⊕
	 * 12= 312
	 */

	public int solution(int a, int b) {

		int resultA = Integer.parseInt(String.valueOf(a) + b);
		int resultB = Integer.parseInt(String.valueOf(b) + a);

		return resultA > resultB ? resultA : resultB;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int a = scan.nextInt();
		int b = scan.nextInt();

		CombineMoreExtensively cme = new CombineMoreExtensively();

		int result = cme.solution(a, b);

		System.out.println(result);
	}
}
