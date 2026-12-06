package Coding20261207;

import java.util.Scanner;

public class StringMultiplication {
	/**
	 * 문자열 my_string과 정수 k가 주어질 때, my_string을 k번 반복한 문자열을 return 하는 solution 함수를 작성해
	 * 주세요.
	 */
	public String solution(String my_String, int k) {

		//String result = "";

//		for (int a = 0; a < k; a++) {
//			result += my_String;
//		}

		//result.trim();

		return my_String.repeat(k);
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
//
		String my_String = "";
		String result = "";
//		// 출력횟수
		int k;
//
		System.out.println("출력할 String 을 입력하세요.:");
		my_String = scan.next();

		System.out.print("몇번 출력할까요?");
		k = scan.nextInt();

//		for (int a = 0; a < k; a++) {
//			result += my_String;
//		}
//
//		System.out.print(result);
		StringMultiplication sm = new StringMultiplication();

		result = sm.solution(my_String, k);
		System.out.print(result);

	}
}
