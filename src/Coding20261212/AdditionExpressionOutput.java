package Coding20261212;

import java.util.Scanner;

public class AdditionExpressionOutput {

	/**
	 * 두 정수 a, b가 주어질 때 다음과 같은 형태의 계산식을 출력하는 코드를 작성해 보세요. a + b = c
	 */

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("첫번째 정수입력 :");
		int a = scan.nextInt();

		System.out.println("두번째 정수입력 :");
		int b = scan.nextInt();

		int resutl = a + b;

		System.out.print(a + " + " + b + " = " + resutl);

	}
}
