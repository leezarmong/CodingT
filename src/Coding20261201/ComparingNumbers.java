package Coding20261201;

import java.util.Scanner;

/**
 * 정수 num1과 num2가 매개변수로 주어집니다. 두 수가 같으면 1 다르면 -1을 return하도록 solution 함수를 완성해주세요.
 * @tag TEST UPLOAD
 */
public class ComparingNumbers {

	public int solution(int num1, int num2) {

		return num1 == num2 ? 1 : -1;
	}

	// Main
	public static void main(String[] args) {

		// 스케너
		Scanner scan = new Scanner(System.in);

		int num1, num2;

		int answ;
		System.out.println(" 인자가 2개 입력하세요");
		num1 = scan.nextInt();
		num2 = scan.nextInt();

		ComparingNumbers cn = new ComparingNumbers();

		answ = cn.solution(num1, num2);

		System.out.println(" 결과 : " + answ);
		scan.close();
	}
}
