package Coding20261211;

import java.util.Scanner;

public class TextTranslator {

	// String Buffuer
	private static final StringBuffer sb = new StringBuffer();
	/*
	 * 길이가 같은 두 문자열 str1과 str2가 주어집니다. 두 문자열의 각 문자가 앞에서부터 서로 번갈아가면서 한 번씩 등장하는 문자열을
	 * 만들어 return 하는 solution 함수를 완성해 주세요.
	 */

	public String solution(String str1, String str2) {

		int max = Math.max(str1.length(), str2.length());

		for (int a = 0; a < max; a++) {
			if (a < str1.length()) {
				sb.append(str1.charAt(a));
			}
			if (a < str2.length()) {
				sb.append(str2.charAt(a));
			}
		}

		return sb.toString();
	}

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		TextTranslator tt = new TextTranslator();

		String str1, str2;

		System.out.println("문자열 1 번 입력해주세요 : ");
		str1 = scan.next();

		System.out.println("문자열 2 번 입력해주세요 : ");
		str2 = scan.next();

		String result = "";
		result = tt.solution(str1, str2);

		System.out.println(result);
	}
}
