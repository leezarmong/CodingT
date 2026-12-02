package Coding20261202;

import java.util.Scanner;

/**
 * 정수 num1, num2가 매개변수 주어집니다. num1과 num2를 곱한 값을 return 하도록 solution 함수를 완성해주세요.
 * @tag TEST UPLOAD
 */
public class Multiplication {


	public int solution(int num1, int num2) {

		return num1 * num2;
	}

	public static void main(String[] args) {

		int num1 = 0;
		int num2 = 0;
		int ans;

		Scanner scan = new Scanner(System.in);

		System.out.println("두 수 룰 입력 하면 곱한 값이 출력 됩니다. : ");

		try {
			num1 = scan.nextInt();
			num2 = scan.nextInt();
			
		} catch (Exception e) {
			System.out.println("예외 입니다. ");
		}

		Multiplication mp = new Multiplication();
		ans = mp.solution(num1, num2);

		System.out.println(ans);

	}

}
